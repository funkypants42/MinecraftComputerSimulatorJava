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

  public ActRegisters(ActAddressTable addressTable, TextDisplay textDisplay) {
    this.addressTable = addressTable;
    this.textDisplay = textDisplay;
  }

  public int read(int address) {
    ActAddress operation = addressTable.readOperation(address);
    if (operation == null) return 0;

    switch (operation) {
      case GET_PIXEL_VALUE:
        return PixelDisplay.getValueAtPixel();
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
        PixelDisplay.setX(value);
        break;
      case Y_CORD:
        PixelDisplay.setY(value);
        break;
      case SET_PIXEL:
        PixelDisplay.setPixel();
        break;
      case CLEAR_PIXEL:
        PixelDisplay.clearPixel();
        break;
      case SWITCH_PIXEL:
        PixelDisplay.switchPixel();
        break;
      case PUSH_P_BUFFER:
        PixelDisplay.pushPixelBuffer();
        break;
      case CLEAR_P_BUFFER:
        PixelDisplay.clearPixelBuffer();
        break;
      case CLEAR_P_SCREEN:
        PixelDisplay.clearPixelScreen();
        break;
      case SET_ALL_BUFFER:
        PixelDisplay.setAllBuffer();
        break;
      case SET_ALL_SCREEN:
        PixelDisplay.setAllScreen();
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
        PixelDisplay.savePixelValue();
        break;
      default:
        throw new IllegalStateException("Configured read operation for write address: " + operation);
    }
  }
}
