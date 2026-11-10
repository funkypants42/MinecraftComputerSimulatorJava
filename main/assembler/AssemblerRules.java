package main.assembler;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import main.isa.TextCharacterSet;

public final class AssemblerRules {

  private static final Map<String, String> CONDITION_CODES;

  private static final String binaryTag = "%% bin %%";

  static {
    Map<String, String> conditionCodes = new HashMap<>();
    conditionCodes.put("==", "0");
    conditionCodes.put("Z", "0");
    conditionCodes.put("!=", "1");
    conditionCodes.put("!Z", "1");
    conditionCodes.put("NZ", "1");
    conditionCodes.put(">=", "2");
    conditionCodes.put("C", "2");
    conditionCodes.put("<", "3");
    conditionCodes.put("!C", "3");
    conditionCodes.put("NC", "3");
    CONDITION_CODES = Collections.unmodifiableMap(conditionCodes);
  }

  public static Integer characterCode(String token, TextCharacterSet characterSet) {
    if (token.length() < 2 || token.charAt(0) != '"' || token.charAt(token.length() - 1) != '"') {
      return null;
    }

    String value = token.substring(1, token.length() - 1);
    if (value.length() != 1) {
      return null;
    }

    int code = characterSet.codeOf(value.charAt(0));
    return code < 0 ? null : code;
  }

  public static String conditionCode(String condition) {
    return CONDITION_CODES.get(condition.toUpperCase());
  }

  public static String getBinTag() {
    return binaryTag;
  }
}
