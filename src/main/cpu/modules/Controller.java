package main.cpu.modules;

public class Controller {

  private static byte C1 = 0b0;
  private static byte C2 = 0b0; 
  private static byte C3 = 0b0; 


// setC1
// setC2
// setC3


  public static int getC1() {
    return C1 & 0xFF;
  }
  public static int getC2() {
    return C2 & 0xFF;
  }
  public static int getC3() {
    return C3 & 0xFF;
  }
}
