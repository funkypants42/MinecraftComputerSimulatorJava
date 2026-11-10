package main.cpu;

import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.Stack;

import main.ComputerMain;
import main.cpu.modules.TextDisplay;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;

public class Runner {

  private final int[] registers = new int[16];
  private final int[] memory = new int[256];

  private int pc = 0;

  private Stack<Integer> stack = new Stack<>();

  private boolean zFlag = false;
  private boolean cFlag = false;

  private boolean overFlowHappend = false;
  private boolean underFlowHappend = false;

  private int stop = 0;

  private int[][] parts;
  private final ActAddressTable actAddressTable;
  private final TextDisplay textDisplay;
  private final ActRegisters actRegisters;

  public Runner(ActAddressTable addressTable, TextCharacterSet characterSet) {
    this.actAddressTable = addressTable;
    this.textDisplay = new TextDisplay(characterSet);
    this.actRegisters = new ActRegisters(addressTable, textDisplay);
  }

  public ActAddressTable getActAddressTable() {
    return actAddressTable;
  }

  public TextDisplay getTextDisplay() {
    return textDisplay;
  }


  // Steps one clock cycle forward
  public void step() {

    // !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!1    the stack will still keep growing (not good)
    if (stack.size() > 16 && !overFlowHappend) {
      overFlowHappend = true;
    }

    if (pc > 1023) pc = 0;
    
    System.out.println((ComputerMain.highLigter.get(pc)));
    
    int[] instruction = parts[pc];
    int block1 = instruction[2];
    int block2 = instruction[0];
    int block3 = instruction[1];
    int instr = instruction[3];
    
    registers[0] = 0;
    
    pc++;

    int value;
    int address;
    switch (instr) {
      case 0:
        // ADD
        value = getValueOfReg(block2) + getValueOfReg(block1);
        if (block1 != 0 || block2 != 0 || block3 != 0) value = flagUpdate(value);
        registers[block3] = value;
        break;
      case 1:
        // SUB
        value = getValueOfReg(block1) - getValueOfReg(block2); //!⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡⚡
        value = flagUpdate(value);
        registers[block3] = value;
        cFlag = !cFlag;
        break;
      case 2:
        // RSH
        value = getValueOfReg(block1) >>> 1;
        value = flagUpdate(value);
        registers[block3] = value;
        break;
      case 3:
        // AND
        value = getValueOfReg(block2) & getValueOfReg(block1);
        value = flagUpdate(value);
        registers[block3] = value;
        break;
      case 4:
        // NOR
        value = ~(getValueOfReg(block2) | getValueOfReg(block1)) & 0xFF;
        value = flagUpdate(value);
        registers[block3] = value;
        break; 
      case 5:
        // XOR
        value = getValueOfReg(block2) ^ getValueOfReg(block1);
        value = flagUpdate(value);
        registers[block3] = value;
        break;
      case 6:
        // ACTs
        address = ((block2 & 0x7) << 4) | block3;
        // Write
        if ((block2 & 0x8) != 0) {
            actRegisters.write(address, getValueOfReg(block1));
        }
        // Read
        else {
            value = actRegisters.read(address);
            registers[block1] = value;
        }
        break;
      case 7:
        // HLT
        stop = 2;
        break;
      case 8:
        // LDI
        registers[block1] = (block2 << 4) | block3;
        break;
      case 9:
        // BRH
        int condition = block1 >>> 2;
        if ((condition == 0 && zFlag) || (condition == 1 && !zFlag) || (condition == 2 && cFlag) || (condition == 3 && !cFlag)) {
            pc = ((block1 & 0x3) << 8) | (block2 << 4) | block3;
        }
        break;
      case 10:
        // ADI
        value = getValueOfReg(block1) + ((block2 << 4) | block3);
        value = flagUpdate(value);
        registers[block1] = value;
        break;
      case 11:
        // CAL
        //!!!!!!!!!!!!! TODO look here how in the actual computer how it handles a full stack
        stack.push(pc);
        pc = (block1 << 8) | (block2 << 4) | block3;
        break;
      case 12:
        // JMP
        pc = (block1 << 8) | (block2 << 4) | block3;
        break; 
      case 13:
        // RET
        try { pc = stack.pop(); }
        catch(EmptyStackException e) {
          if (!underFlowHappend) underFlowHappend = true;
          pc = 0;
        }
        break;
      case 14:
        // LOD
        address = (getValueOfReg(block1) + parseSigned(block3, 4)) & 0xFF;
        registers[block2] = memory[address];
        break;
      case 15:
        // STR
        address = (getValueOfReg(block1) + parseSigned(block3, 4)) & 0xFF;
        int valueToStore = getValueOfReg(block2);
        memory[address] = valueToStore & 0xFF;
        break;      
      default:
        stop = 1;
        return;
    }
  }


  // === Helpers ===
  private static int parseSigned(int value, int width) {
    if ((value & (1 << (width - 1))) != 0) value = value - (1 << width);
    
    return value;
  }

  private int getValueOfReg(int register) {
    return registers[register];
  }

  private Integer flagUpdate(int value) {

    zFlag = false;
    cFlag = false;
    
    if (value > 255 || value < 0) cFlag = true;

    value &= 0XFF;

    if (value == 0) zFlag = true;

    return value;
  }


  // === Geters ===
  public boolean getFlagC() {
      return cFlag;
  }

  public boolean getFlagZ() {
      return zFlag;
  }

  public int getPC() {
      return pc;
  }

  public boolean getOverFlow() {
      return overFlowHappend;
  }
  
  public boolean getUnderFlow() {
      return underFlowHappend;
  }
  
  public int getRegister(String key) {
      return registers[Integer.parseInt(key.substring(1))];
  }
  
  public int getMemory(int key) {
      return memory[key];
  }

  public int getStop() {
    return stop;
  }

  public Stack<Integer> getStack() {
    return stack;
  }


  // === Seters ===
  public void setCode(String code) {
    String[] lines = code.split("\\R+");
    parts = new int[lines.length][4];
    for (int i = 0; i < lines.length; i++) {
      String[] blocks = lines[i].trim().split("\\s+");
      for (int j = 0; j < 4; j++) {
        parts[i][j] = Integer.parseInt(blocks[j], 2);
      }
    }
  }

  public void reset() {
    cFlag = false;
    zFlag = false;
    stop = 0;
    overFlowHappend = false;
    underFlowHappend = false;
    pc = 0;
    stack.clear();
    Arrays.fill(registers, 0);
    Arrays.fill(memory, 0);
  }     
}
