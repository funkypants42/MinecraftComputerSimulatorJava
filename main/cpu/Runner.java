package main.cpu;

import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.Stack;

public class Runner {

  private static HashMap<String, Integer> regList = new HashMap<>();
  private static HashMap<Integer, Integer> memList = new HashMap<>();

  private static int pc = 0;

  private static Stack<Integer> stack = new Stack<>();

  private static boolean zFlag = false;
  private static boolean cFlag = false;

  private static boolean overFlowHappend = false;
  private static boolean underFlowHappend = false;

  private static int stop = 0;

  private static String[] parts;


  // Steps one clock cycle forward
  public static void step() {

    // !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!1    the stack will still keep growing (not good)
    if (stack.size() > 16 && !overFlowHappend) {
      overFlowHappend = true;
    }

    if (pc > 1023) pc = 0;
    
    String[] blocks = parts[pc].trim().split("\\s+");
    
    String block1 = blocks[2];
    String block2 = blocks[0];
    String block3 = blocks[1];
    String instr  = blocks[3];

    regList.put("r0", 0);
    
    pc++;

    int value;
    int address;
    switch (instr) {
      case "0000":
        // ADD
        value = getValueOfReg(block2) + getValueOfReg(block1);
        if (!block1.equals("0000") || !block2.equals("0000") || !block3.equals("0000")) value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        break;
      case "0001":
          // SUB
        value = getValueOfReg(block1) - getValueOfReg(block2); //!⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        cFlag = !cFlag;
        break;
      case "0010":
        // RSH
        value = getValueOfReg(block1) >>> 1;
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        break;
      case "0011":
        // AND
        value = getValueOfReg(block2) & getValueOfReg(block1);
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        break;
      case "0100":
        // NOR
        value = ~(getValueOfReg(block2) | getValueOfReg(block1)) & 0xFF;
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        break; 
      case "0101":
        // XOR
        value = getValueOfReg(block2) ^ getValueOfReg(block1);
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block3, 2), value);
        break;
      case "0110":
        // ACTs
        address = Integer.parseInt(block2.substring(1, 4) + block3, 2);
        // Write
        if (block2.charAt(0) == '1') {
            ActRegisters.write(address, getValueOfReg(block1));
        }
        // Read
        else {
            value = ActRegisters.read(address);
            regList.put("r" + Integer.parseInt(block1, 2), value);
        }
        break;
      case "0111":
        // HLT
        stop = 2;
        break;
      case "1000":
        // LDI
        regList.put("r" + Integer.parseInt(block1, 2), Integer.parseInt(block2 + block3, 2));
        break;
      case "1001":
        // BRH
        String cond = block1.substring(0,2);
        if ((cond.equals("00") && zFlag) || (cond.equals("01") && !zFlag) || (cond.equals("10") && cFlag) || (cond.equals("11") && !cFlag)) {
            pc = Integer.parseInt(block1.substring(2) + block2 + block3, 2);
        }
        break;
      case "1010":
        // ADI
        value = getValueOfReg(block1) + Integer.parseInt(block2 + block3, 2);
        value = flagUpdate(value);
        regList.put("r" + Integer.parseInt(block1, 2), value);
        break;
      case "1011":
        // CAL
        //!!!!!!!!!!!!! TODO look here how in the actual computer how it handles a full stack
        stack.push(pc);
        pc = Integer.parseInt(block1 + block2 + block3, 2);
        break;
      case "1100":
        // JMP
        pc = Integer.parseInt(block1 + block2 + block3, 2);
        break; 
      case "1101":
        // RET
        try { pc = stack.pop(); }
        catch(EmptyStackException e) {
          if (!underFlowHappend) underFlowHappend = true;
          pc = 0;
        }
        break;
      case "1110":
        // LOD
        address = (getValueOfReg(block1) + parseSigned(block3, 4)) & 0xFF;
        regList.put("r" + Integer.parseInt(block2, 2), memList.get(address));
        break;
      case "1111":
        // STR
        address = (getValueOfReg(block1) + parseSigned(block3, 4)) & 0xFF;
        int valueToStore = getValueOfReg(block2);
        memList.put(address, valueToStore & 0xFF);
        break;      
      default:
        stop = 1;
        return;
    }
  }


  // === Helpers ===
  private static int parseSigned(String binary, int width) {
      int value = Integer.parseInt(binary, 2);
  
      if ((value & (1 << (width - 1))) != 0) value = value - (1 << width);
      
      return value;
  }

  private static int getValueOfReg(String reg) {
      return regList.get("r" + Integer.parseInt(reg, 2));
  }

  private static Integer flagUpdate(int value) {

      zFlag = false;
      cFlag = false;
      
      if (value > 255 || value < 0) cFlag = true;

      value &= 0XFF;

      if (value == 0) zFlag = true;

      return value;
  }


  // === Geters ===
  public static boolean getFlagC() {
      return cFlag;
  }

  public static boolean getFlagZ() {
      return zFlag;
  }

  public static int getPC() {
      return pc;
  }

  public static boolean getOverFlow() {
      return overFlowHappend;
  }
  
  public static boolean getUnderFlow() {
      return underFlowHappend;
  }
  
  public static int getRegister(String key) {
      return regList.get(key);
  }
  
  public static int getMemory(int key) {
      return memList.get(key);
  }

  public static int getStop() {
    return stop;
  }


  // === Seters ===
  public static void setCode(String code) {
    parts = code.split("\\R+");
  }

  public static void reset() {
      cFlag = false;
      zFlag = false;
      stop = 0;
      overFlowHappend = false;
      underFlowHappend = false;
      pc = 0;
      for (int i = 0; i < 16; i++) regList.put("r" + i, 0);
      for (int i = 0; i < 256; i++) memList.put(i, 0);
  }     
}
