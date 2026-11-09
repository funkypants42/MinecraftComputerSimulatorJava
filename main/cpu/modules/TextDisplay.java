package main.cpu.modules;

import main.isa.TextCharacterSet;

//import java.util.ArrayList;

public class TextDisplay{

  private static final int CHAR_COUNT = 64;

  private static final char[] textDisplay = new char[CHAR_COUNT];
  private static final char[] textDisplayBuffer = new char[CHAR_COUNT];

  private static char charValue = ' ';
  private static int charPos = 0;

  public static char[] getTextDisplay() {
    return textDisplay;
  }

  public static void reset() {
    setCharPos(0);
    setCharValue(0);
    clearTextScreen();
  }

  public static void setCharValue(int value) {
    charValue = TextCharacterSet.characterAt(value % 64);
  }

  public static void setCharPos(int pos) {
    charPos = pos % 64;
  }

  public static void drawChar() {
    textDisplayBuffer[charPos] = charValue;
  }
  
  public static void drawCharOnAll() {
    for (int i = 0; i < CHAR_COUNT; i++) {
      textDisplayBuffer[i] = charValue;
    } 
  }

  public static void pushTextBuffer() {
    System.arraycopy(textDisplayBuffer, 0, textDisplay, 0, CHAR_COUNT);
  }

  public static void clearTextBufer() {
    for (int i = 0; i < CHAR_COUNT; i++) textDisplayBuffer[i] = ' ';
  }

  public static void clearTextScreen() {
    clearTextBufer();
    pushTextBuffer();
  }

  public static int getCharPos() {
    return charPos;
  }

  public static int getCharValue() {
    return charValue;
  }
}
