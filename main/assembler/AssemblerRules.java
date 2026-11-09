package main.assembler;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class AssemblerRules {

  private static final Map<String, Integer> CHARACTER_CODES;
  private static final Map<String, String> CONDITION_CODES;

  static {
    Map<String, Integer> characterCodes = new HashMap<>();
    characterCodes.put("\" \"", 0);
    characterCodes.put("\"A\"", 1);
    characterCodes.put("\"B\"", 2);
    characterCodes.put("\"C\"", 3);
    characterCodes.put("\"D\"", 4);
    characterCodes.put("\"E\"", 5);
    characterCodes.put("\"F\"", 6);
    characterCodes.put("\"G\"", 7);
    characterCodes.put("\"H\"", 8);
    characterCodes.put("\"I\"", 9);
    characterCodes.put("\"J\"", 10);
    characterCodes.put("\"K\"", 11);
    characterCodes.put("\"L\"", 12);
    characterCodes.put("\"M\"", 13);
    characterCodes.put("\"N\"", 14);
    characterCodes.put("\"O\"", 15);
    characterCodes.put("\"P\"", 16);
    characterCodes.put("\"Q\"", 17);
    characterCodes.put("\"R\"", 18);
    characterCodes.put("\"S\"", 19);
    characterCodes.put("\"T\"", 20);
    characterCodes.put("\"U\"", 21);
    characterCodes.put("\"V\"", 22);
    characterCodes.put("\"W\"", 23);
    characterCodes.put("\"X\"", 24);
    characterCodes.put("\"Y\"", 25);
    characterCodes.put("\"Z\"", 26);
    characterCodes.put("\"0\"", 27);
    characterCodes.put("\"1\"", 28);
    characterCodes.put("\"2\"", 29);
    characterCodes.put("\"3\"", 30);
    characterCodes.put("\"4\"", 31);
    characterCodes.put("\"5\"", 32);
    characterCodes.put("\"6\"", 33);
    characterCodes.put("\"7\"", 34);
    characterCodes.put("\"8\"", 35);
    characterCodes.put("\"9\"", 36);
    characterCodes.put("\".\"", 37);
    characterCodes.put("\",\"", 38);
    characterCodes.put("\"_\"", 39);
    characterCodes.put("\":\"", 40);
    characterCodes.put("\";\"", 41);
    characterCodes.put("\"!\"", 42);
    characterCodes.put("\"?\"", 43);
    characterCodes.put("\"\"", 44);
    characterCodes.put("\"'\"", 45);
    characterCodes.put("\"`\"", 46);
    characterCodes.put("\"+\"", 47);
    characterCodes.put("\"-\"", 48);
    characterCodes.put("\"=\"", 49);
    characterCodes.put("\"[\"", 50);
    characterCodes.put("\"]\"", 51);
    characterCodes.put("\"{\"", 52);
    characterCodes.put("\"}\"", 53);
    characterCodes.put("\"<\"", 54);
    characterCodes.put("\">\"", 55);
    characterCodes.put("\"(\"", 56);
    characterCodes.put("\")\"", 57);
    characterCodes.put("\"/\"", 58);
    characterCodes.put("\"\\\"", 59);
    characterCodes.put("\"^\"", 60);
    characterCodes.put("\"*\"", 61);
    characterCodes.put("\"%\"", 62);
    characterCodes.put("\"⏹\"", 63);
    CHARACTER_CODES = Collections.unmodifiableMap(characterCodes);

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

  private AssemblerRules() {}

  public static Integer characterCode(String character) {
    return CHARACTER_CODES.get(character);
  }

  public static String conditionCode(String condition) {
    return CONDITION_CODES.get(condition.toUpperCase());
  }
}
