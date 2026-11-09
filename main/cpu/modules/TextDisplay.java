package main.cpu.modules;

import java.util.ArrayList;

public class TextDisplay{

  private static final int CHAR_COUNT = 64;

  private static final char[] textDisplay = new char[CHAR_COUNT];
  private static final char[] textDisplayBuffer = new char[CHAR_COUNT];

  private static char charValue = ' ';
  private static int charPos = 0;

  private static ArrayList<Character> characters = new ArrayList<>();

  public static void init() {

    for (int i = 0; i < CHAR_COUNT; i++) {
      textDisplay[i] = ' ';
      textDisplayBuffer[i] = ' ';
    }

    characters.add(' ');
    characters.add('A');
    characters.add('B');
    characters.add('C');
    characters.add('D');
    characters.add('E');
    characters.add('F');
    characters.add('G');
    characters.add('H');
    characters.add('I');
    characters.add('J');
    characters.add('K');
    characters.add('L');
    characters.add('M');
    characters.add('N');
    characters.add('O');
    characters.add('P');
    characters.add('Q');
    characters.add('R');
    characters.add('S');
    characters.add('T');
    characters.add('U');
    characters.add('V');
    characters.add('W');
    characters.add('X');
    characters.add('Y');
    characters.add('Z');

    characters.add('0');
    characters.add('1');
    characters.add('2');
    characters.add('3');
    characters.add('4');
    characters.add('5');
    characters.add('6');
    characters.add('7');
    characters.add('8');
    characters.add('9');

    characters.add('.');
    characters.add(',');
    characters.add('_');
    characters.add(':');
    characters.add(';');
    characters.add('!');
    characters.add('?');
    characters.add('"');
    characters.add('\'');
    characters.add('`');
    characters.add('+');
    characters.add('-');
    characters.add('=');
    characters.add('[');
    characters.add(']');
    characters.add('{');
    characters.add('}');
    characters.add('<');
    characters.add('>');
    characters.add('(');
    characters.add(')');
    characters.add('/');
    characters.add('\\');
    characters.add('^');
    characters.add('*');
    characters.add('%');
    characters.add('⏹');
  }

  public static char[] getTextDisplay() {
    return textDisplay;
  }

  public static void reset() {
    setCharPos(0);
    setCharValue(0);
    clearTextScreen();
  }

  public static void setCharValue(int value) {
    charValue = characters.get(value % 64);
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