package main.isa;

public final class TextCharacterSet {
  
  // Must be 64 characters long 
  private static final char[] CHARACTERS = {
    ' ', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I',
    'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S',
    'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
    '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
    '.', ',', '_', ':', ';', '!', '?', '"', '\'', '`',
    '+', '-', '=', '[', ']', '{', '}', '<', '>', '(',
    ')', '/', '\\', '^', '*', '%', '⏹'
  };
  
  public static char characterAt(int code) {
    return CHARACTERS[code];
  }

  public static int codeOf(char character) {
    for (int i = 0; i < CHARACTERS.length; i++) {
      if (CHARACTERS[i] == character) return i;
    }
    return -1;
  }
}