package main.isa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TextCharacterSet {

  private static final int CHARACTER_COUNT = 64;

  private final char[] characters;

  private TextCharacterSet(char[] characters) {
    this.characters = characters.clone();
  }

  public static TextCharacterSet load(Path path) throws IOException {
    char[] characters = new char[CHARACTER_COUNT];
    boolean[] assignedCodes = new boolean[CHARACTER_COUNT];
    boolean[] assignedCharacters = new boolean[Character.MAX_VALUE + 1];
    StringBuilder errors = new StringBuilder();
    int lineNumber = 0;

    for (String line : Files.readAllLines(path)) {
      lineNumber++;
      String content = line.split("#", 2)[0].trim();
      if (content.isEmpty()) continue;

      String[] fields = content.split("\\|", -1);
      if (fields.length != 2) {
        addError(errors, path, lineNumber, "expected: code | 'character'");
        continue;
      }

      int code;
      try {
        code = Integer.parseInt(fields[0].trim());
      } catch (NumberFormatException e) {
        addError(errors, path, lineNumber, "code must be an integer");
        continue;
      }
      if (code < 0 || code >= CHARACTER_COUNT) {
        addError(errors, path, lineNumber, "code must be between 0 and 63");
        continue;
      }

      Character character = parseCharacter(fields[1].trim());
      if (character == null) {
        addError(errors, path, lineNumber, "expected exactly one character in single quotes");
        continue;
      }
      if (assignedCodes[code]) {
        addError(errors, path, lineNumber, "duplicate character code " + code);
        continue;
      }

      characters[code] = character;
      assignedCodes[code] = true;
      assignedCharacters[character] = true;
    }

    for (int code = 0; code < CHARACTER_COUNT; code++) {
      if (!assignedCodes[code]) {
        if (errors.length() > 0) errors.append('\n');
        errors.append(path).append(": missing character code ").append(code);
      }
    }

    if (errors.length() > 0) {
      throw new IOException("Invalid character ROM:\n" + errors);
    }

    return new TextCharacterSet(characters);
  }

  public char characterAt(int code) {
    if (code < 0 || code >= characters.length) {
      throw new IndexOutOfBoundsException("Character code must be between 0 and 63: " + code);
    }
    return characters[code];
  }

  public int codeOf(char character) {
    for (int i = 0; i < characters.length; i++) {
      if (characters[i] == character) return i;
    }
    return -1;
  }

  private static Character parseCharacter(String token) {
    if (token.length() < 3 || token.charAt(0) != '\'' || token.charAt(token.length() - 1) != '\'') {
      return null;
    }

    String value = token.substring(1, token.length() - 1);
    if (value.length() == 1) return value.charAt(0);
    if (value.length() != 2 || value.charAt(0) != '\\') return null;

    switch (value.charAt(1)) {
      case '\\': return '\\';
      case '\'': return '\'';
      case 'n': return '\n';
      case 'r': return '\r';
      case 't': return '\t';
      case '0': return '\0';
      default: return null;
    }
  }

  private static void addError(StringBuilder errors, Path path, int lineNumber, String message) {
    if (errors.length() > 0) errors.append('\n');
    errors.append(path).append(':').append(lineNumber).append(": ").append(message);
  }

  private static String printable(char character) {
    return Character.isISOControl(character) ? String.format("\\u%04X", (int) character) : "'" + character + "'";
  }
}
