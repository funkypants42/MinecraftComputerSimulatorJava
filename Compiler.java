import java.util.ArrayList;
import java.util.HashMap;

public class Compiler {

    private ArrayList<String> lineList;

    public Compiler() {


        new FunkyError("Fuck you", "Thats why");



        // Load code
        lineList = new ArrayList<>(ComputerMain.textInTextArea.lines().toList());

prints(lineList);
        // ===== PASS 0: Remove comments, trim =====
        for (int i = 0; i < lineList.size(); i++) {
            String line = lineList.get(i);
            int commentIndex = line.indexOf("#");
            if (commentIndex != -1) {
                line = line.substring(0, commentIndex);
            }
            lineList.set(i, line.trim());
        }
prints(lineList);
        // Highlight real lines
        for (int i = 0; i < lineList.size(); i++) {
            if (!lineList.get(i).isEmpty()) {
                ComputerMain.highLigter.add(i);
            }
        }

        HashMap<String, Integer> labelsMap = new HashMap<>();
        HashMap<String, String> definitionsMap = new HashMap<>();

// ===== PASS 1: Definitions + Labels =====
int instructionIndex = 0;

for (int i = 0; i < lineList.size(); i++) {

    String line = lineList.get(i);
    boolean countsAsInstruction = true;

    // ----- EMPTY -----
    if (line.isEmpty()) {
        lineList.remove(i--);
        continue;
    }

    // ----- DEFINITIONS -----
    if (line.startsWith("define -> ")) {

        String defLine = line.substring(10).trim();
        int sep = defLine.indexOf(" ");

        if (sep == -1) {
            error("Definition must be: define -> name value");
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
            error("Definition value must be a number: " + defValue);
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

prints(lineList);
        // ===== PASS 2: Validation + Symbol Resolution =====
        for (int i = 0; i < lineList.size(); i++) {
            

            // TODO Fix so tat some labels and definitions in some instruction cant be so long or something like that

            String[] parts = lineList.get(i).split("\\s+", 2);
            String instr = parts[0].toUpperCase();
            String[] ops = parts.length > 1 ? parts[1].split("\\s+") : new String[0];

            // ---- resolve symbols ----
            for (int j = 0; j < ops.length; j++) {
                if (definitionsMap.containsKey(ops[j])) {
                    ops[j] = definitionsMap.get(ops[j]);
                } else if (labelsMap.containsKey(ops[j])) {
                    ops[j] = labelsMap.get(ops[j]).toString();
                }
            }

            switch (instr) {

            // === 3 REG ===
                case "ADD":
                case "SUB":
                case "AND":
                case "NOR":
                case "XOR":
                    requireCount(ops, 3);
                    requireRegisters(ops);
                    break;

            // === 2 REG ===
                case "RSH":
                case ">>":
                    requireCount(ops, 2);
                    requireRegisters(ops);
                    break;

                case "LSH":
                case "<<":
                    requireCount(ops, 2);
                    requireRegisters(ops);
                    instr = "ADD";
                    ops = new String[]{ops[0], ops[0], ops[1]};
                    break;

                case "COM":
                    requireCount(ops, 2);
                    requireRegisters(ops);
                    instr = "CMP";
                    ops = new String[]{ops[0], ops[1], "R0"};
                    break;

            // === 1 REG ===
                case "INC":
                    requireCount(ops, 1);
                    requireRegister(ops[0]);
                    instr = "ADI";
                    ops = new String[]{ops[0], "1"};
                    break;

                case "DEC":
                    requireCount(ops, 1);
                    requireRegister(ops[0]);
                    instr = "ADI";
                    ops = new String[]{ops[0], "-1"};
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
                    requireCount(ops, 1);
                    requireNumber(ops[0]);
                    break;

            // === 1 CONDITION + 1 NUMBER ===
                case "BRH":
                    requireCount(ops, 2);
                    if (!ops[0].matches("(<=|>=|==|!=|<|>)")) {
                        error("Invalid BRH condition: " + ops[0]);
                    }
                    requireNumber(ops[1]);
                    break;

            // === 1 MODE, 1 NUMBER, 1 REG ===
                case "ACT":
                    requireCount(ops, 3);
                    if (!ops[0].matches("[RW]")) {
                        error("Invalid ACT mode: " + ops[0]);
                    }
                    requireNumber(ops[1]);
                    requireRegister(ops[2]);
                    break;

            // === REG + NUMBER ===
                case "LDI":
                case "ADI":
                    requireCount(ops, 2);
                    requireRegister(ops[0]);
                    requireNumber(ops[1]);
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
                    requireNumber(ops[2]);
                    break;

                default:
                    error("Unknown instruction: " + instr);
            }
            for (int j = 0; j < ops.length; j++) {
                ops[j] = ops[j].toUpperCase();
            }
            lineList.set(i, instr + " " + String.join(" ", ops));
        }
prints(lineList);
        containsHLT();
        isCorrectAmount();
    }

    // ===== Helpers =====

    private void requireCount(String[] ops, int n) {
        if (ops.length != n) error("Expected " + n + " operands");
    }

    private void requireRegister(String op) {
        if (!op.toUpperCase().matches("R(1[0-5]|[0-9])")) {
            error("Invalid register: " + op);
        }
    }

    private void requireRegisters(String[] ops) {
        for (String o : ops) requireRegister(o);
    }

    private void requireNumber(String op) {
        if (!op.matches("-?\\d+")) {
            error("Invalid number: " + op);
        }
    }

    private void error(String msg) {
        throw new RuntimeException("Compile error: " + msg);
    }

    private void containsHLT() {
        for (String line : lineList) {
            if (line.split("\\s+")[0].equalsIgnoreCase("HLT")) return;
        }
        throw new RuntimeException("No HLT instruction found");
    }

    private void isCorrectAmount() {
        if (lineList.size() > 1024) {
            throw new RuntimeException("Too many instructions");
        }
    }
    private void prints(ArrayList<String> linelist2) {
        for (String line : linelist2) {
            System.out.println(line);
        }
    }
}
