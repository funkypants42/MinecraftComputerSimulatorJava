package main.cpu;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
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
    int lineNumber = 0;

    for (String line : Files.readAllLines(path)) {
      lineNumber++;

      if (line.startsWith("#") || line.trim().isEmpty()) continue;

      String[] fields = line.replace(" ", "").split("\\|");
      if (fields.length != 3) {
        throw invalidEntry(path, lineNumber, "expected: R/W | address | NAME");
      }

      ActAddress.Direction direction;
      if (fields[0].equalsIgnoreCase("R")) {
        direction = ActAddress.Direction.READ;
      } else if (fields[0].equalsIgnoreCase("W")) {
        direction = ActAddress.Direction.WRITE;
      } else {
        throw invalidEntry(path, lineNumber, "direction must be R or W");
      }

      int address;
      try {
        address = Integer.parseInt(fields[1]);
      } catch (NumberFormatException e) {
        throw invalidEntry(path, lineNumber, "address must be an integer");
      }
      if (address < 0 || address >= ADDRESS_COUNT) {
        throw invalidEntry(path, lineNumber, "address must be between 0 and 63");
      }

      ActAddress operation;
      if (fields[2].equals("NOT_IMPLEMENTED")) continue;
      try {
        operation = ActAddress.valueOf(fields[2]);
      } catch (IllegalArgumentException e) {
        throw invalidEntry(path, lineNumber, "unknown operation " + fields[2]);
      }
      if (operation.getDirection() != direction) {
        throw invalidEntry(path, lineNumber, operation + " is not a " + direction + " operation");
      }
      if (addresses.containsKey(operation)) {
        throw invalidEntry(path, lineNumber, "duplicate operation " + operation);
      }

      ActAddress[] addressMap = direction == ActAddress.Direction.READ
          ? readAddresses
          : writeAddresses;
      if (addressMap[address] != null) {
        throw invalidEntry(path, lineNumber, "address " + address + " is already assigned to " + addressMap[address]);
      }

      addresses.put(operation, address);
      addressMap[address] = operation;


    }

    for (ActAddress operation : ActAddress.values()) {
      if (!addresses.containsKey(operation)) {
        throw new IOException(path + ": missing address for " + operation);
      }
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

  public ActAddress readOperation(int address) {
    return address >= 0 && address < ADDRESS_COUNT ? readAddresses[address] : null;
  }

  public ActAddress writeOperation(int address) {
    return address >= 0 && address < ADDRESS_COUNT ? writeAddresses[address] : null;
  }

  private static IOException invalidEntry(Path path, int lineNumber, String message) {
    return new IOException(path + ":" + lineNumber + ": " + message);
  }
}
