package main.isa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ActAddressTable {

  private static final int ADDRESS_COUNT = 64;

  private final Map<ActAddress, Integer> addresses;
  private final ActAddress[] readAddresses;
  private final ActAddress[] writeAddresses;

  private ActAddressTable(
      Map<ActAddress, Integer> addresses,
      ActAddress[] readAddresses,
      ActAddress[] writeAddresses) {
    this.addresses = Map.copyOf(addresses);
    this.readAddresses = readAddresses.clone();
    this.writeAddresses = writeAddresses.clone();
  }

  public static ActAddressTable load(Path path) throws IOException {
    Map<ActAddress, Integer> addresses = new EnumMap<>(ActAddress.class);
    ActAddress[] readAddresses = new ActAddress[ADDRESS_COUNT];
    ActAddress[] writeAddresses = new ActAddress[ADDRESS_COUNT];
    List<String> errors = new ArrayList<>();
    int lineNumber = 0;

    for (String line : Files.readAllLines(path)) {
      lineNumber++;

      int commentIndex = line.indexOf("#");
      if (commentIndex >= 0) line = line.substring(0, commentIndex);
      if (line.trim().isEmpty()) continue;

      String[] fields = line.split("\\|", -1);
      if (fields.length != 3) {
        errors.add(formatError(path, lineNumber, "expected: R/W | address | NAME"));
        continue;
      }

      for (int i = 0; i < fields.length; i++) fields[i] = fields[i].trim();

      ActAddress.Direction direction;
      if (fields[0].equalsIgnoreCase("R")) {
        direction = ActAddress.Direction.READ;
      } else if (fields[0].equalsIgnoreCase("W")) {
        direction = ActAddress.Direction.WRITE;
      } else {
        errors.add(formatError(path, lineNumber, "direction must be R or W"));
        continue;
      }

      Integer address;
      try {
        address = Integer.parseInt(fields[1]);
      } catch (NumberFormatException e) {
        errors.add(formatError(path, lineNumber, "address must be an integer"));
        continue;
      }
      if (address < 0 || address >= ADDRESS_COUNT) {
        errors.add(formatError(path, lineNumber, "address must be between 0 and 63"));
        continue;
      }

      if (fields[2].isEmpty()) {
        errors.add(formatError(path, lineNumber, "operation name is required"));
        continue;
      }

      ActAddress operation;
      if (fields[2].equals("NOT_IMPLEMENTED")) continue;
      try {
        operation = ActAddress.valueOf(fields[2].toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException e) {
        errors.add(formatError(path, lineNumber, "unknown operation " + fields[2]));
        continue;
      }

      boolean validEntry = true;
      if (operation.getDirection() != direction) {
        errors.add(formatError(path, lineNumber, operation + " is not a " + direction + " operation"));
        validEntry = false;
      }
      if (addresses.containsKey(operation)) {
        errors.add(formatError(path, lineNumber, "duplicate operation " + operation));
        validEntry = false;
      }

      ActAddress[] addressMap = direction == ActAddress.Direction.READ
          ? readAddresses
          : writeAddresses;
      if (addressMap[address] != null) {
        errors.add(formatError(path, lineNumber, "address " + address + " is already assigned to " + addressMap[address]));
        validEntry = false;
      }

      if (!validEntry) continue;
      addresses.put(operation, address);
      addressMap[address] = operation;
    }

    for (ActAddress operation : ActAddress.values()) {
      if (!addresses.containsKey(operation)) {
        errors.add(path + ": missing address for " + operation);
      }
    }

    if (!errors.isEmpty()) {
      throw new IOException("Invalid ACT address configuration:\n- " + String.join("\n- ", errors));
    }

    return new ActAddressTable(addresses, readAddresses, writeAddresses);
  }

  public int get(ActAddress operation) {
    Integer address = addresses.get(operation);
    if (address == null) {
      throw new IllegalArgumentException("No address configured for " + operation);
    }
    return address;
  }

  public ActAddress operation(String name) {
    try {
      return ActAddress.valueOf(name.toUpperCase(Locale.ROOT));
    } catch (IllegalArgumentException e) {
      return null;
    }
  }

  public ActAddress readOperation(int address) {
    return address >= 0 && address < ADDRESS_COUNT ? readAddresses[address] : null;
  }

  public ActAddress writeOperation(int address) {
    return address >= 0 && address < ADDRESS_COUNT ? writeAddresses[address] : null;
  }

  private static String formatError(Path path, int lineNumber, String message) {
    return path + ":" + lineNumber + ": " + message;
  }
}
