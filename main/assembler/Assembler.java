package main.assembler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import funkycomponents.FunkyError;
import main.isa.ActAddress;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;

public class Assembler {

  private ArrayList<String> lineList;
  private ArrayList<String> lineListMashine;
  private ArrayList<Integer> sourceLineNumbers;

  private boolean errorHappend = false;
  private String errorList = "Error when assembling file:\n";

  private String instr;
  private String[] ops;
  private int currentSourceLine = -1;
  private final ActAddressTable actAddressTable;
  private final TextCharacterSet characterSet;

  public Assembler(String textToBeAssembled, ActAddressTable actAddressTable, TextCharacterSet characterSet) {
    
    this.actAddressTable = actAddressTable;
    this.characterSet = characterSet;

    final String binaryTag = AssemblerRules.getBinTag();

    // Loads the code from code area
    lineList = new ArrayList<>(textToBeAssembled.lines().toList());
    lineListMashine = new ArrayList<>();
    sourceLineNumbers = new ArrayList<>();
    for (int i = 0; i < lineList.size(); i++) {
      sourceLineNumbers.add(i + 1);
    }

    if (lineList.isEmpty() || lineList.get(0).trim().indexOf(binaryTag) == -1) {

      // Make two hashmaps to hold labels and defintions
      HashMap<String, Integer> labelsMap = new HashMap<>();
      HashMap<String, String> definitionsMap = new HashMap<>();
      HashMap<String, ActAddress> actAddressDefinitions = new HashMap<>();

      // ===== PASS 0: Remove comments and add to highlighter =====
        for (int i = 0; i < lineList.size(); i++) {
          String line = lineList.get(i);
          int commentIndex = line.indexOf("#");
          if (commentIndex != -1) {
            line = line.substring(0, commentIndex);
          }
          lineList.set(i, line.trim());
        }
/*
if (!lineList.get(i).isEmpty()) {
            ComputerMain.highLigter.add(i);     //! NOT IMPLEMENTED
          }
          */

      // ===== PASS 1: Removes empty lines and find Definitions and Labels =====
        int instructionIndex = 0;
        for (int i = 0; i < lineList.size(); i++) {

          currentSourceLine = sourceLineNumbers.get(i);
          String line = lineList.get(i);
          boolean countsAsInstruction = true;

          // ----- EMPTY -----
          if (line.isEmpty()) {
            lineList.remove(i);
            sourceLineNumbers.remove(i);
            i--;
            continue;
          }

          // ----- DEFINITIONS -----
          if (line.matches("(?i)^define(?:\\s|$).*")) {
            String definition = line.substring("define".length()).trim();
            int arrow = definition.indexOf("->");
            int secondArrow = arrow == -1 ? -1 : definition.indexOf("->", arrow + 2);

            if (arrow == -1 || secondArrow != -1) {
              error("Definition syntax must be: define name -> value: " + line, currentSourceLine);
              lineList.remove(i);
              sourceLineNumbers.remove(i);
              i--;
              continue;
            }

            String defName = definition.substring(0, arrow).trim();
            String defValue = definition.substring(arrow + 2).trim();
            if (!defName.matches("[A-Za-z_][A-Za-z0-9_]*")) {
              error("Invalid definition name: " + defName, currentSourceLine);
            } else if (definitionsMap.containsKey(defName)) {
              error("Duplicate definition: " + defName, currentSourceLine);
            } else {
              ActAddress addressDefinition = actAddressTable.operation(defValue);
              if (addressDefinition != null) {
                try {
                  definitionsMap.put(defName, Integer.toString(actAddressTable.get(addressDefinition)));
                  actAddressDefinitions.put(defName, addressDefinition);
                } catch (IllegalArgumentException e) {
                  error("No configured ACT address for " + addressDefinition, currentSourceLine);
                }
              } else if (!defValue.matches("-?\\d+")) {
                error("The value of definition " + defName + " must be an integer or ACT address name", currentSourceLine);
              } else {
                try {
                  Integer.parseInt(defValue);
                  definitionsMap.put(defName, defValue);
                } catch (NumberFormatException e) {
                  error("The value of definition " + defName + " is outside the supported integer range", currentSourceLine);
                }
              }
            }

            lineList.remove(i);
            sourceLineNumbers.remove(i);
            i--;
            continue;
          }

          // ----- LABELS -----
          if (line.matches("[A-Za-z_][A-Za-z0-9_]*:.*")) {

            int labelIndex = line.indexOf(":");
            String labelName = line.substring(0, labelIndex);

            if (labelsMap.containsKey(labelName)) {
              error("Duplicate label: " + labelName, currentSourceLine);
            }

            labelsMap.put(labelName, instructionIndex);

            String rest = line.substring(labelIndex + 1).trim();
            if (rest.isEmpty()) {
              lineList.remove(i);
              sourceLineNumbers.remove(i);
              i--;
              countsAsInstruction = false;
              continue;
            } else {
              lineList.set(i, rest);
            }
          }

          if (countsAsInstruction) {
            instructionIndex++;
          }
        }
        
      // ===== PASS 2: Validation + Symbol Resolution =====
        containsHLT();
        isCorrectAmount();
        for (int i = 0; i < lineList.size(); i++) {

          currentSourceLine = sourceLineNumbers.get(i);
          String[] parts = lineList.get(i).split("\\s+", 2);
          instr = parts[0].toUpperCase();
          ops = parts.length > 1 ? parseOperands(parts[1]) : new String[0];
          String[] sourceOps = ops.clone();

          // ---- Resolve definitions and lables ----
          for (int j = 0; j < ops.length; j++) {
            if (definitionsMap.containsKey(ops[j])) {
              ops[j] = definitionsMap.get(ops[j]);
            } else if (labelsMap.containsKey(ops[j])) {
              ops[j] = labelsMap.get(ops[j]).toString();
            } else if (ops[j].startsWith("\"") && ops[j].endsWith("\"")) {
              Integer characterCode = AssemblerRules.characterCode(ops[j], characterSet);
              if (characterCode != null) {
                ops[j] = String.valueOf(characterCode);
              } else {
                error("Unknown character: " + ops[j], currentSourceLine);
              }
            }
          }

          switch (instr) {

          // === 3 REG ===
            case "ADD":
            case "SUB":
            case "AND":
            case "NOR":
            case "XOR":
              if (!(requireCount(ops, 3))) {  
                break;
              }
              requireRegisters(ops);
              break;

          // === 2 REG ===
            case ">>":
              instr = "RSH";
            case "RSH":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              requireRegisters(ops);
              break;
            case "LSH":
            case "<<":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              requireRegisters(ops);
              instr = "ADD";
              ops = new String[]{ops[0], ops[0], ops[1]};
              break;
            case "CMP":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              requireRegisters(ops);
              instr = "SUB";
              ops = new String[]{ops[0], ops[1], "R0"};
              break;
            case "MOV":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              requireRegisters(ops);
              instr = "ADD";
              ops = new String[]{ops[0], "R0", ops[1]};
              break;

          // === 1 REG ===
            case "INC":
              if (!(requireCount(ops, 1))) {  
                break;
              }
              requireRegister(ops[0]);
              instr = "ADI";
              ops = new String[]{ops[0], "1"};
              break;
            case "DEC":
              if (!(requireCount(ops, 1))) {  
                break;
              }
              requireRegister(ops[0]);
              instr = "ADI";
              ops = new String[]{ops[0], "255"};
              break;

          // === NO OPERANDS ===
            case "HLT":
            case "RET":
              requireCount(ops, 0);
              break;
            case "NOP":
              requireCount(ops, 0);
              instr = "ADD";
              ops = new String[]{"R0", "R0", "R0"};
              break;

          // === 1 NUMBER ===
            case "JMP":
            case "CAL":
              if (!(requireCount(ops, 1))) {  
                break;
              }
              requireNumber(ops[0], 0, 1023);
              break;

          // === 1 CONDITION + 1 NUMBER ===
            case "BRH":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              String conditionCode = AssemblerRules.conditionCode(ops[0]);
              if (conditionCode != null) {
                ops[0] = conditionCode;
              }
              else error("Invalid BRH condition, " + ops[0] + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
      
              requireNumber(ops[1], 0, 1023);
              break;

          // === 1 REG, 1 MODE, 1 NUMBER ===
            case "ACT":
              if (ops.length == 2) {
                ActAddress operation = resolveActAddress(sourceOps[1], actAddressDefinitions);
                if (operation != null) {
                  ops = new String[] {
                    ops[0],
                    operation.getDirection() == ActAddress.Direction.READ ? "R" : "W",
                    Integer.toString(actAddressTable.get(operation))
                  };
                  sourceOps = new String[] {
                    sourceOps[0],
                    ops[1],
                    sourceOps[1]
                  };
                } else {
                  ActAddress inferredOperation = inferActAddress(ops[1]);
                  if (inferredOperation == null) {
                    error("ACT without an R/W mode needs a named ACT address or an unambiguous numeric address", currentSourceLine);
                    break;
                  }
                  ops = new String[] {
                    ops[0],
                    inferredOperation.getDirection() == ActAddress.Direction.READ ? "R" : "W",
                    ops[1]
                  };
                  sourceOps = new String[] {
                    sourceOps[0],
                    ops[1],
                    sourceOps[1]
                  };
                }
              } else if (ops.length != 3) {
                error("ACT needs 2 or 3 operands", currentSourceLine);
                break;
              }
              requireRegister(ops[0]);
              ops[1] = ops[1].toUpperCase(Locale.ROOT);
              if (!ops[1].matches("[RW]")) {
                error("Invalid ACT mode, " + ops[1] + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
              }
              ActAddress operation = resolveActAddress(sourceOps[2], actAddressDefinitions);
              if (operation != null) {
                ActAddress.Direction expectedDirection = ops[1].equals("R")
                    ? ActAddress.Direction.READ
                    : ActAddress.Direction.WRITE;
                if (operation.getDirection() != expectedDirection) {
                  error("ACT address " + operation + " cannot be used with mode " + ops[1], currentSourceLine);
                } else {
                  ops[2] = Integer.toString(actAddressTable.get(operation));
                }
              } else if (ops[2].matches("-?\\d+")) {
                requireNumber(ops[2], 0, 127);
              } else {
                error("Unknown ACT address name: " + ops[2], currentSourceLine);
              }
              break;

          // === REG + NUMBER ===
            case "LDI":
            case "ADI":
              if (!(requireCount(ops, 2))) {  
                break;
              }
              requireRegister(ops[0]);
              requireNumber(ops[1], 0, 255);
              break;

          // === 2 REG + NUMBER ===
            case "STR":
            case "LOD":
              if (ops.length == 2) {
                ops = new String[]{ops[0], ops[1], "0"};
              } else if (ops.length != 3) {
                error(instr + " needs 2 or 3 operands", currentSourceLine);
                break;
              }
              requireRegister(ops[0]);
              requireRegister(ops[1]);
              requireNumber(ops[2], -8, 7);
              break;

            default:
              error("Unknown instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
          }

          for (int j = 0; j < ops.length; j++) {
            ops[j] = ops[j].toUpperCase();
          }
          if (ops.length == 0) {
            lineList.set(i, instr);
          } else {
            lineList.set(i, instr + " " + String.join(" ", ops));
          }
        }

      // If error(s) has happend then there is no need to continue
      if (errorHappend) {
        return;
      }
      
      // ===== PASS 3: Symbols To Numbers =====
        for (int i = 0; i < lineList.size(); i++) {
          String[] parts = lineList.get(i).split("\\s+", 2);
          instr = parts[0].toUpperCase();
          ops = parts.length > 1 ? parts[1].split("\\s+") : new String[0];

          switch (instr) {
            case "ADD":
              lineListMashine.add("0000" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinary("" + ops[2].substring(1), 4));
              break;
            case "SUB":
              lineListMashine.add("0001" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinary("" + ops[2].substring(1), 4));
              break;
            case "RSH":
              lineListMashine.add("0010" + toBinary("" + ops[0].substring(1), 4) + "0000" + toBinary("" + ops[1].substring(1), 4));
              break;
            case "AND":
              lineListMashine.add("0011" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinary("" + ops[2].substring(1), 4));
              break;
            case "NOR":
              lineListMashine.add("0100" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinary("" + ops[2].substring(1), 4));
              break;
            case "XOR":
              lineListMashine.add("0101" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinary("" + ops[2].substring(1), 4));
              break;
            case "ACT":
              lineListMashine.add("0110" + toBinary("" + ops[0].substring(1), 4)+ ((ops[1].toUpperCase().matches("R")) ? "0": "1") + toBinary(ops[2], 7));
              break;
            case "HLT":
              lineListMashine.add("0111" + "0000" + "0000" + "0000");
              break;
            case "LDI":
              lineListMashine.add("1000" + toBinary("" + ops[0].substring(1), 4) + toBinary(ops[1], 8));
              break;
            case "BRH":
              lineListMashine.add("1001" + toBinary(ops[0], 2) + toBinary(ops[1], 10));
              break;
            case "ADI":
              lineListMashine.add("1010" + toBinary("" + ops[0].substring(1), 4) + toBinary(ops[1], 8));
              break;
            case "CAL":
              lineListMashine.add("1011" + "00" + toBinary(ops[0], 10));
              break;
            case "JMP":
              lineListMashine.add("1100" + "00" + toBinary(ops[0], 10));
              break;
            case "RET":
              lineListMashine.add("1101" + "0000" + "0000" + "0000");
              break;
            case "LOD":
              lineListMashine.add("1110" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinarySigned(Integer.parseInt(ops[2]), 4));
              break;
            case "STR":;
              lineListMashine.add("1111" + toBinary("" + ops[0].substring(1), 4) + toBinary("" + ops[1].substring(1), 4) + toBinarySigned(Integer.parseInt(ops[2]), 4));
              break;
            default:
              error("This error should never happen", -1);
          }
        }

      // ===== PASS 4: Change the order of the "blocks" ====== 
        for (int i = 0; i < lineListMashine.size(); i++) {

          String line = lineListMashine.get(i);

          String block1 = line.substring(0, 4);
          String block2 = line.substring(4, 8);
          String block3 = line.substring(8, 12);
          String block4 = line.substring(12, 16);

          lineListMashine.set(i, block3 + " " + block4 + " " + block2 + " " + block1);
        }
      }
      else {
        String binaryText = String.join("\n", lineList.subList(1, lineList.size()));
        BinaryCheacker binC = new BinaryCheacker(binaryText);
        if (binC.errorHappend()) {
          new FunkyError((String) binC.getErrorList());
        }
        else {
          lineListMashine.addAll(binaryText.lines().toList());
        }
      }

    // ===== PASS 5: Add NOP's to make code length 1024 =====
    for (int i = 0; i < 1024 - lineListMashine.size(); i++) {
      lineListMashine.add("0000 0000 0000 0000");
    }
  }

  // ===== Helpers =====
  private String[] parseOperands(String operandString) {
    ArrayList<String> operands = new ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean inQuotes = false;
    for (char c : operandString.toCharArray()) {
      if (c == '"' && !inQuotes) {
        inQuotes = true;
        current.append(c);
      } else if (c == '"' && inQuotes) {
        inQuotes = false;
        current.append(c);
        operands.add(current.toString());
        current.setLength(0);
      } else if (c == ' ' && !inQuotes) {
        if (current.length() > 0) {
          operands.add(current.toString());
          current.setLength(0);
        }
      } else {
        current.append(c);
      }
    }
    if (current.length() > 0) {
      operands.add(current.toString());
    }
    return operands.toArray(new String[0]);
  }

  private String toBinary(String value, int width) {
    return String.format("%" + width + "s",Integer.toBinaryString(Integer.parseInt(value))).replace(' ', '0');
  }

  private ActAddress resolveActAddress(
      String token,
      HashMap<String, ActAddress> actAddressDefinitions) {
    ActAddress definition = actAddressDefinitions.get(token);
    return definition != null ? definition : actAddressTable.operation(token);
  }

  private ActAddress inferActAddress(String addressToken) {
    int address;
    try {
      address = Integer.parseInt(addressToken);
    } catch (NumberFormatException e) {
      return null;
    }

    ActAddress readOperation = actAddressTable.readOperation(address);
    ActAddress writeOperation = actAddressTable.writeOperation(address);
    if (readOperation == null) return writeOperation;
    if (writeOperation == null) return readOperation;
    return null;
  }


  //! NOT USED
  public TextCharacterSet getCharacterSet() {
    return characterSet;
  }

  private String toBinarySigned(int value, int width) {
    int mask = (1 << width) - 1;
    int twosComplement = value & mask;
    return String.format("%" + width + "s",
            Integer.toBinaryString(twosComplement))
            .replace(' ', '0');
  }

  private void error(String msg, int atLine) {
    errorHappend = true;
    if (atLine != -1) errorList += "- " + (atLine) + ": " + msg + "\n";
    else errorList += "- " + msg + "\n";
  }

  private boolean requireCount(String[] ops, int n) {
    if (ops.length != n)  {
      error("Expected " + n + " operands at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
      return false;
    }
    return true;
  }

  private void requireRegister(String op) {
    if (!op.toUpperCase().matches("R(1[0-5]|[0-9])")) error("Invalid register, " + op + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
  }

  private void requireRegisters(String[] ops) {
      for (String o : ops) requireRegister(o);
  }

  private void requireNumber(String op, int min, int max) {
    int value;
    try {
      value = Integer.parseInt(op);
    } catch (NumberFormatException e) {
      if (op.matches("-?\\d+")) {
        error("Number is outside the supported integer range, " + op + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
      } else {
      error("Invalid number, " + op + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
      }
      return;
    }

    if (value < min || value > max) {
      error("Expected a number between " + min + " and " + max + ", got " + op + ", at instruction: " + instr + " " + String.join(" ", ops), currentSourceLine);
    }
  }

  private void containsHLT() {
    for (String line : lineList) {
      if (line.split("\\s+")[0].equalsIgnoreCase("HLT")) return;
    }
    error("No HLT instruction was found", -1);
  }

  private void isCorrectAmount() {
    if (lineList.size() > 1024) error("Too many instructions ( " + lineList.size() + " )", -1);
  }

  public boolean errorHappend() {
    return this.errorHappend;
  }

  public String getErrorList() {
    return this.errorList;
  }

  public ArrayList<String> getMachineCode() {
    return this.lineListMashine;
  }
}
