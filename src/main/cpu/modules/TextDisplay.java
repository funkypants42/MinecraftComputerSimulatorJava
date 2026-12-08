package main.cpu.modules;

import java.util.Arrays;

import main.isa.TextCharacterSet;

public final class TextDisplay {

  private static final int CHARACTER_COUNT = 64;

  private final TextCharacterSet characterSet;
  private final char[] textDisplay = new char[CHARACTER_COUNT];
  private final char[] textDisplayBuffer = new char[CHARACTER_COUNT];

  private int charValue;
  private int charPos;

  public TextDisplay(TextCharacterSet characterSet) {
    this.characterSet = characterSet;
    reset();
  }

  
  public char[] getTextDisplay() {
    return textDisplay.clone();
  }
 
  public int getCharPos() {
    return charPos;
  }

  public int getCharValue() {
    return charValue;
  }


  public void reset() {
    charPos = 0;
    charValue = 0;
    Arrays.fill(textDisplay, ' ');
    Arrays.fill(textDisplayBuffer, ' ');
  }

  public void setCharValue(int value) {
    charValue = value % CHARACTER_COUNT;
  }

  public void setCharPos(int pos) {
    charPos = pos % CHARACTER_COUNT;
  }

  public void drawChar() {
    textDisplayBuffer[charPos] = characterSet.characterAt(charValue);
  }

  public void drawCharOnAll() {
    Arrays.fill(textDisplayBuffer, characterSet.characterAt(charValue));
  }

  public void pushTextBuffer() {
    System.arraycopy(textDisplayBuffer, 0, textDisplay, 0, CHARACTER_COUNT);
  }

  public void clearTextBuffer() {
    Arrays.fill(textDisplayBuffer, ' ');
  }

  public void clearTextScreen() {
    clearTextBuffer();
    pushTextBuffer();
  }
}
