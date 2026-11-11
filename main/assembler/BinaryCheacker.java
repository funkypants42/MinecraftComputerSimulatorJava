package main.assembler;

import java.util.ArrayList;

public class BinaryCheacker {

  private boolean errorHappend = false;
  private String errorList = "Error when parsing binary file:\n";

  public BinaryCheacker(String textToBeAssembled) {
    ArrayList<String> lineList = new ArrayList<>(textToBeAssembled.lines().toList());

    if (lineList.size() > 1024) {
      error("- Binary file is too large");
    }

    for (int i = 0; i < lineList.size(); i++) {
      String line = lineList.get(i).trim();

      if (line.equals("")) {
        error("- " + (i + 2) + ": Binary file cant hold an empty line");
        continue;
      }

      String[] arguments = line.split(" ");

      if (arguments.length != 4) {
        error("- " + (i + 2) + ": Each line must hold 4 half bytes");
        continue;
      }

      for (int j = 0; j < arguments.length; j++) {
        for (int jj = 0; jj < arguments[j].length(); jj++) {
          char character = arguments[j].charAt(jj);
          if ((character != '0' && character != '1') || arguments[j].length() != 4) {
            error("- " + (i + 2) + ": " + arguments[j] + " is not a half byte");
            break;
          }
        }
      }
    }

    if (errorHappend) {
      return;
    }
  }

  // === Helpers ===
  private void error(String msg) {
    errorHappend = true;
    errorList += msg + "\n";
  }


  // === Geters ===
  public boolean getErrorHappend() {
    return this.errorHappend;
  }

  public String getErrorList() {
    return this.errorList;
  }
}
