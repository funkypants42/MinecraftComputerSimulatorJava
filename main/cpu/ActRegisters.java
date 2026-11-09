package main.cpu;

import main.cpu.modules.PixelDisplay;
import main.cpu.modules.RandomNumberGen;
import main.cpu.modules.TextDisplay;
import main.pagepanelright.ControllerPanel;

public class ActRegisters {

  // Read Addresses
  private static final int GET_PIXEL_VALUE = 0;
  private static final int RANDOM_NUMBER_1 = 1;
  private static final int RANDOM_NUMBER_2 = 2;
  private static final int RANDOM_NUMBER_3 = 3;
  private static final int RANDOM_NUMBER_4 = 4;
  private static final int GET_CONTROLLER_1 = 5;
  private static final int GET_CONTROLLER_2 = 6;
  private static final int GET_CONTROLLER_3 = 7;
  
  // Write Addresses
  private static final int X_CORD = 62;
  private static final int Y_CORD = 63;
  private static final int SET_PIXEL = 61;
  private static final int CLEAR_PIXEL = 60;
  private static final int SWITCH_PIXEL = 59;
  private static final int PUSH_P_BUFFER = 58;
  private static final int ClEAR_P_BUFFER = 57;
  private static final int CLEAR_P_SCREEN = 56;
  private static final int SET_ALL_BUFFER = 55;
  private static final int SET_ALL_SCREEN = 54;
  
  private static final int SET_CHAR_VALUE = 53;
  private static final int SET_CHAR_POS = 52;
  private static final int DRAW_CHAR = 51;
  private static final int DRAW_CHAR_ON_ALL = 50;
  private static final int PUSH_T_BUFFER = 49;
  private static final int CLEAR_T_BUFFER = 48;
  private static final int CLEAR_T_SCREEN = 47;

  private static final int SAVE_PIXEL_VALUE = 46;

  public static int read(int address) {

    switch (address) {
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
        return 0;
    }
  } 

  public static void write(int address, int value) {
      
    switch (address) {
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
      case ClEAR_P_BUFFER:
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
        TextDisplay.setCharValue(value);
        break;   
      case SET_CHAR_POS:
        TextDisplay.setCharPos(value);
        break;   
      case DRAW_CHAR:
        TextDisplay.drawChar();
        break;   
      case DRAW_CHAR_ON_ALL:
        TextDisplay.drawCharOnAll();
        break;
      case PUSH_T_BUFFER:
        TextDisplay.pushTextBuffer();
        break;  
      case CLEAR_T_BUFFER:
        TextDisplay.clearTextBufer();
        break;  
      case CLEAR_T_SCREEN:
        TextDisplay.clearTextScreen();
        break;
      case SAVE_PIXEL_VALUE:
        PixelDisplay.savePixelValue();
        break;
    }
  }
}




/*
x coord and y coord ONLY set the x / y ccord memory in display


BASE VALUES
PD_VALUE: 0
PD_ALL: 0
PD_PIXEL_ALLOW: false




Set Pixel
- Set PD_VALUE to 1
- Set PD_PIXEL_ALLOW to true



Clear Pixel
- "Set PD_VALUE to 0"
- Set PD_PIXEL_ALLOW to true

Switch Pixel
- Set PD_PIXEL_ALLOW to true
-//! something with swicth pxel


Puch pBuffer
- Set PD_BUFFER to 1   //? timing

Clear pBuffer
- "Set PD_VALUE to 0"
- Set PD_ALL to 1   

Clear pScreen
- "Set PD_VALUE to 0"
- Set PD_ALL to 1  
- Set PD_BUFFER to 1   //? timing

Set All Buffer
- Set PD_VALUE to 1
- Set PD_ALL to 1  

Set All Screen
- Set PD_VALUE to 1
- Set PD_ALL to 1  
- Set PD_BUFFER to 1   //? timing


*/