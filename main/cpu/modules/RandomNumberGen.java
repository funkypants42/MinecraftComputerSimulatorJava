package main.cpu.modules;

import main.pagepanelleft.InfoModulPanel;

public class RandomNumberGen {

  private static int number = 67; 

  // tap positions

  public static void reset() {
    number = 67;
  }

  public static int random1() {
    next();
    return number;  // 0 - 255
  }

  public static int random2() {
    next();
    return number >> 4; // 0 - 15
  }

  public static int random3() {
    next();
    return number >> 5; // 0 - 7
  }

  public static int random4() {
    next();
    return number >> 8; // 0 - 1
  }

  private static void next() {
    number = ((number << 2) + number + 1) & 0xFF;
    InfoModulPanel.update();
  }

  // Only to be accced by InfoModulPanel
  public static int getCurrentNumber() {
    return number;
  }
}
