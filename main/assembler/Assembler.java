package main.assembler;

import java.util.ArrayList;
import java.util.HashMap;

public class Assembler {

  private ArrayList<String> lineList;

  private ArrayList<String> lineListMashine;

  private boolean errorHappend = false;
  private String errorList = "";

  private String instr;
  private String[] ops;

  public Assembler(String textToBeAssembled) {

    // Loads the code from code area
    lineList = new ArrayList<>(textToBeAssembled.lines().toList());

    // Make two hashmaps to hold labels and defintions
    HashMap<String, Integer> labelsMap = new HashMap<>();
    HashMap<String, String> definitionsMap = new HashMap<>();

    // Hashmap that holds the diffrent conditions
    HashMap<String, String> conditionMap = new HashMap<>();
      conditionMap.put("==", "0");
      conditionMap.put("Z", "0");
      conditionMap.put("!=", "1");
      conditionMap.put("!Z", "1");
      conditionMap.put("NZ", "1");
      conditionMap.put(">=", "2");
      conditionMap.put("C", "2");
      conditionMap.put("<", "3");
      conditionMap.put("!C", "3");
      conditionMap.put("NC", "3");

    
    HashMap<String, Integer> charMap = new HashMap<>();
      charMap.put("\" \"", 0);
      charMap.put("\"A\"", 1);
      charMap.put("\"B\"", 2);
      charMap.put("\"C\"", 3);
      charMap.put("\"D\"", 4);
      charMap.put("\"E\"", 5);
      charMap.put("\"F\"", 6);
      charMap.put("\"G\"", 7);
      charMap.put("\"H\"", 8);
      charMap.put("\"I\"", 9);
      charMap.put("\"J\"", 10);
      charMap.put("\"K\"", 11);
      charMap.put("\"L\"", 12);
      charMap.put("\"M\"", 13);
      charMap.put("\"N\"", 14);
      charMap.put("\"O\"", 15);
      charMap.put("\"P\"", 16);
      charMap.put("\"Q\"", 17);
      charMap.put("\"R\"", 18);
      charMap.put("\"S\"", 19);
      charMap.put("\"T\"", 20);
      charMap.put("\"U\"", 21);
      charMap.put("\"V\"", 22);
      charMap.put("\"W\"", 23);
      charMap.put("\"X\"", 24);
      charMap.put("\"Y\"", 25);
      charMap.put("\"Z\"", 26);

      charMap.put("\"0\"", 27);
      charMap.put("\"1\"", 28);
      charMap.put("\"2\"", 29);
      charMap.put("\"3\"", 30);
      charMap.put("\"4\"", 31);
      charMap.put("\"5\"", 32);
      charMap.put("\"6\"", 33);
      charMap.put("\"7\"", 34);
      charMap.put("\"8\"", 35);
      charMap.put("9", 36);

      charMap.put("\".\"", 37);
      charMap.put("\",\"", 38);
      charMap.put("\"_\"", 39);
      charMap.put("\":\"", 40);
      charMap.put("\";\"", 41);
      charMap.put("\"!\"", 42);
      charMap.put("\"?\"", 43);
      charMap.put("\"\"", 44);
      charMap.put("\"'\"", 45);
      charMap.put("\"`\"", 46);
      charMap.put("\"+\"", 47);
      charMap.put("\"-\"", 48);
      charMap.put("\"=\"", 49);
      charMap.put("\"[\"", 50);
      charMap.put("\"]\"", 51);
      charMap.put("\"{\"", 52);
      charMap.put("\"}\"", 53);
      charMap.put("\"<\"", 54);
      charMap.put("\">\"", 55);
      charMap.put("\"(\"", 56);
      charMap.put("\")\"", 57);
      charMap.put("\"/\"", 58);
      charMap.put("\"\\\"", 59);
      charMap.put("\"^\"", 60);
      charMap.put("\"*\"", 61);
      charMap.put("\"%\"", 62);
      charMap.put("\"⏹\"", 63);

    


    // ===== PASS 0: Remove comments and add to highlighter =====
      for (int i = 0; i < lineList.size(); i++) {
        String line = lineList.get(i);
        int commentIndex = line.indexOf("#");
        if (commentIndex != -1) {
          line = line.substring(0, commentIndex);
        }
        lineList.set(i, line.trim());
        if (!lineList.get(i).isEmpty()) {
          //  ComputerMain.highLigter.add(i);     // NOT IMPLEMENTED
        }
      }

    // ===== PASS 1: Removes empty lines and find Definitions and Labels =====
      int instructionIndex = 0;
      for (int i = 0; i < lineList.size(); i++) {

        String line = lineList.get(i);
        boolean countsAsInstruction = true;

        // ----- EMPTY -----
        if (line.isEmpty()) {
          lineList.remove(i--);
          continue;
        }

        // ----- DEFINITIONS -----    //!CHANGE THIS
        if (line.startsWith("define -> ")) {

          String defLine = line.substring(10).trim();
          int sep = defLine.indexOf(" ");

          if (sep == -1) {
            error("Definition is not defined correctly: " + line);
          }

          String defName = defLine.substring(0, sep);
          String defValue = defLine.substring(sep + 1);

          if (!defName.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            error("Invalid definition name: " + defName);
          }

          if (definitionsMap.containsKey(defName)) {
            error("Duplicate definition: " + defName);
          }

          if (!defValue.matches("-?\\d+")) {
            error("The value of the definition " + defName +  " must be a number");
          }

          definitionsMap.put(defName, defValue);
          lineList.remove(i--);
          continue;
        }

        // ----- LABELS -----
        if (line.matches("[A-Za-z_][A-Za-z0-9_]*:.*")) {

          int labelIndex = line.indexOf(":");
          String labelName = line.substring(0, labelIndex);

          if (labelsMap.containsKey(labelName)) {
            error("Duplicate label: " + labelName);
          }

          labelsMap.put(labelName, instructionIndex);

          String rest = line.substring(labelIndex + 1).trim();
          if (rest.isEmpty()) {
            lineList.remove(i--);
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
        
        String[] parts = lineList.get(i).split("\\s+", 2);
        instr = parts[0].toUpperCase();
        ops = parts.length > 1 ? parseOperands(parts[1]) : new String[0];

        // ---- Resolve definitions and lables ----
        for (int j = 0; j < ops.length; j++) {
          if (definitionsMap.containsKey(ops[j])) {
            ops[j] = definitionsMap.get(ops[j]);
          } else if (labelsMap.containsKey(ops[j])) {
            ops[j] = labelsMap.get(ops[j]).toString();
          } else if (ops[j].startsWith("\"") && ops[j].endsWith("\"")) {
            if (charMap.containsKey(ops[j])) {
              ops[j] = String.valueOf(charMap.get(ops[j]));
            } else {
              error("Unknown character: " + ops[j]);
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
          case "RSH":
            if (!(requireCount(ops, 2))) {  
              break;
            }
            requireRegisters(ops);
            break;
          case ">>":
            if (!(requireCount(ops, 2))) {  
              break;
            }
            requireRegisters(ops);
            instr = "RSH";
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
            if (!requireNumber(ops[0])) {
              if (Integer.parseInt(ops[0]) > 1023 || Integer.parseInt(ops[0]) < 0) error("Expected a number bewteen 1023 and 0 at instruction: " + instr + " " + String.join(" ", ops));
            }
            break;

        // === 1 CONDITION + 1 NUMBER ===
          case "BRH":
            if (!(requireCount(ops, 2))) {  
              break;
            }
            if (conditionMap.containsKey(ops[0].toUpperCase())) {
              ops[0] = conditionMap.get(ops[0].toUpperCase()).toString();
            }
            else error("Invalid BRH condition, " + ops[0] + ", at instruction: " + instr + " " + String.join(" ", ops));
    
            if (!requireNumber(ops[1])) {
              if (Integer.parseInt(ops[1]) > 1023 || Integer.parseInt(ops[1]) < 0) error("Expected a number bewteen 1023 and 0 at instruction: " + instr + " " + String.join(" ", ops));
            }
            break;

        // === 1 REG, 1 MODE, 1 NUMBER ===
          case "ACT":
            if (!(requireCount(ops, 3))) {  
              break;
            }
            requireRegister(ops[0]);
            if (!ops[1].matches("[RW]")) {
                error("Invalid ACT mode, " + ops[1] + ", at instruction: " + instr + " " + String.join(" ", ops));
            }
            if (!requireNumber(ops[2])) {
              if (Integer.parseInt(ops[2]) > 127 || Integer.parseInt(ops[2]) < 0) error("Expected a number bewteen 127 and 0 at instruction: " + instr + " " + String.join(" ", ops));
            }
            
            break;

        // === REG + NUMBER ===
          case "LDI":
          case "ADI":
            if (!(requireCount(ops, 2))) {  
              break;
            }
            requireRegister(ops[0]);
            if (!requireNumber(ops[1])) {
              if (Integer.parseInt(ops[1]) > 255 || Integer.parseInt(ops[1]) < 0) error("Expected a number bewteen 255 and 0 at instruction: " + instr + " " + String.join(" ", ops));
            }
            break;

        // === 2 REG + NUMBER ===
          case "STR":
          case "LOD":
            if (ops.length == 2) {
              ops = new String[]{ops[0], ops[1], "0"};
            } else if (ops.length != 3) {
              error("STR/LOD needs 2 or 3 operands");
            }
            requireRegister(ops[0]);
            requireRegister(ops[1]);
            if (!requireNumber(ops[2])) {
              if (Integer.parseInt(ops[2]) > 7 || Integer.parseInt(ops[2]) < -8) error("Expected a number bewteen 7 and -8 at instruction: " + instr + " " + String.join(" ", ops));
            }
            break;

          default:
            error("Unknown instruction: " + instr + " " + String.join(" ", ops));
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

    // if error(s) has happend then there is no need to conntinue
    if (errorHappend) {
      return;
    }
    
    // ===== PASS 3: Symbols To Numbers =====
    lineListMashine = new ArrayList<>();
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
            error("This error should never happen");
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

    // ===== PASS 5: Add NOP's to make code length 1024 =====
      int times = 1024 - lineListMashine.size();
      for (int i = 0; i < times; i++) {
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

  private String toBinarySigned(int value, int width) {
    int mask = (1 << width) - 1;
    int twosComplement = value & mask;
    return String.format("%" + width + "s",
            Integer.toBinaryString(twosComplement))
            .replace(' ', '0');
  }

  private void error(String msg) {
    errorHappend = true;
    errorList += msg + "\n";
  }

  private boolean requireCount(String[] ops, int n) {
    if (ops.length != n)  {
      error("Expected " + n + " operands at instruction: " + instr + " " + String.join(" ", ops));
      return false;
    }
    return true;
  }

  private void requireRegister(String op) {
    if (!op.toUpperCase().matches("R(1[0-5]|[0-9])")) error("Invalid register, " + op + ", at instruction: " + instr + " " + String.join(" ", ops));
  }

  private void requireRegisters(String[] ops) {
      for (String o : ops) requireRegister(o);
  }

  private boolean requireNumber(String op) {
    if (!op.matches("-?\\d+")) {
      error("Invalid number, " + op + ", at instruction: " + instr + " " + String.join(" ", ops));
      return true;
    }
    return false;
  }

  private void containsHLT() {
    for (String line : lineList) {
      if (line.split("\\s+")[0].equalsIgnoreCase("HLT")) return;
    }
    error("No HLT instruction was found");
  }

  private void isCorrectAmount() {
    if (lineList.size() > 1024) error("Too many instructions ( " + lineList.size() + " )");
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