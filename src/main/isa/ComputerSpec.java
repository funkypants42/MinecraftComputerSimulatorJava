package main.isa;

public final class ComputerSpec {
  public static final int REGISTER_COUNT = 16;
  public static final int MEMORY_SIZE = 256;
  public static final int PC_COUNT = 1024;
  public static final int STACK_COUNT = 16;



  // Instruction Memory
    public static final int TOTAL_AMOUNT_OF_BITS = 16384;
    public static final int TOTAL_AMOUNT_OF_INSTRUCTIONS = 1024;
    // Per instruction
      public static final int INSTRUCTION_LENGTH_IN_BITS = 16;
      public static final int SPACE_BETWEEN_EACH_BIT_IN_AN_INSTRUCTION = 2;
    // Per row
      public static final int ROW_LENGTH_IN_INTRUCTIONS = 32;
      public static final int SPACE_BETWEEN_EACH_INSTRUCTION_IN_A_ROW_SMALL = 2;
      public static final int SPACE_BETWEEN_EACH_INSTRUCTION_IN_A_ROW_BIG = 5;
    // Per Col
      public static final int COLUMN_LENGTH_IN_INTRUCTIONS = 32;
}