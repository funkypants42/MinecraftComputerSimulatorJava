package main.cpu;

import main.cpu.modules.PixelDisplay;
import main.cpu.modules.RandomNumberGen;
import main.cpu.modules.TextDisplay;
import main.isa.ActAddress;
import main.isa.ActAddressTable;
import main.pagepanelright.ControllerPanel;

public final class ActRegisters {

  private final ActAddressTable addressTable;
  private final TextDisplay textDisplay;
  private final PixelDisplay pixelDisplay;

  public ActRegisters(ActAddressTable addressTable, TextDisplay textDisplay, PixelDisplay pixelDisplay) {
    this.addressTable = addressTable;
    this.textDisplay = textDisplay;
    this.pixelDisplay = pixelDisplay;
  }

  public int read(int address) {
    ActAddress operation = addressTable.readOperation(address);
    if (operation == null) return 0;

    switch (operation) {
      case GET_PIXEL_VALUE:
        return pixelDisplay.getValueAtPixel();
      case RANDOM_NUMBER_1:
        return RandomNumberGen.random1();
      case RANDOM_NUMBER_2:
        return RandomNumberGen.random2();
      case RANDOM_NUMBER_3:
        return RandomNumberGen.random3();
      case RANDOM_NUMBER_4:
        return RandomNumberGen.random4();
      case GET_CONTROLLER_1:
        return ControllerPanel.getC1();
      case GET_CONTROLLER_2:
        return ControllerPanel.getC2();
      case GET_CONTROLLER_3:
        return ControllerPanel.getC3();
      default:
        // NOT HANDLED
        throw new IllegalStateException("Configured write operation for read address: " + operation);
    }
  }

  public void write(int address, int value) {
    ActAddress operation = addressTable.writeOperation(address);
    if (operation == null) return;

    switch (operation) {
      case X_CORD:
        pixelDisplay.setX(value);
        break;
      case Y_CORD:
        pixelDisplay.setY(value);
        break;
      case SET_PIXEL:
        pixelDisplay.setPixel();
        break;
      case CLEAR_PIXEL:
        pixelDisplay.clearPixel();
        break;
      case SWITCH_PIXEL:
        pixelDisplay.switchPixel();
        break;
      case PUSH_P_BUFFER:
        pixelDisplay.pushPixelBuffer();
        break;
      case CLEAR_P_BUFFER:
        pixelDisplay.clearPixelBuffer();
        break;
      case CLEAR_P_SCREEN:
        pixelDisplay.clearPixelScreen();
        break;
      case SET_ALL_BUFFER:
        pixelDisplay.setAllBuffer();
        break;
      case SET_ALL_SCREEN:
        pixelDisplay.setAllScreen();
        break;
      case SET_CHAR_VALUE:
        textDisplay.setCharValue(value);
        break;
      case SET_CHAR_POS:
        textDisplay.setCharPos(value);
        break;
      case DRAW_CHAR:
        textDisplay.drawChar();
        break;
      case DRAW_CHAR_ON_ALL:
        textDisplay.drawCharOnAll();
        break;
      case PUSH_T_BUFFER:
        textDisplay.pushTextBuffer();
        break;
      case CLEAR_T_BUFFER:
        textDisplay.clearTextBuffer();
        break;
      case CLEAR_T_SCREEN:
        textDisplay.clearTextScreen();
        break;
      case SAVE_PIXEL_VALUE:
        pixelDisplay.savePixelValue();
        break;
      default:
        throw new IllegalStateException("Configured read operation for write address: " + operation);
    }
  }
}
