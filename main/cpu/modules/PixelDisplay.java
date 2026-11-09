package main.cpu.modules;

import config.UIConstants;

public class PixelDisplay { 
 
  private static final int PIXELS = 128; 

  private static int x_cord = 0;
  private static int y_cord = 0;
  private static int savedValue = 0;

  private static boolean[][] pixelDisplay = new boolean[128][128];
  private static boolean[][] pixelDisplayBuffer = new boolean[128][128];

  public static void init() {     
    // Sets all values in the pixel display as false
      for (int i = 0; i < PIXELS; i++) {
        for (int j = 0; j < PIXELS; j++) {
          pixelDisplay[i][j] = false;
          pixelDisplayBuffer[i][j] = false;
        } 
      }
  }

  public static boolean[][] getPixelDisplay() {
    return pixelDisplay;
  }

  // Resets the screen to defualt
    public static void reset() {
        setX(0);
        setY(0);
        clearPixelScreen();
    }

  // ACT functions that can be called during run time of code
    public static int getValueAtPixel() {
        return savedValue;
    }

    public static void setX(int value) {
        x_cord = value % 128;
    }
   
    public static void setY(int value) {
        y_cord = value % 128;
    }
    
    public static void setPixel() {
        pixelDisplayBuffer[y_cord][x_cord] = true;
    }
    
    public static void clearPixel() {
        pixelDisplayBuffer[y_cord][x_cord] = false;
    }
    
    public static void switchPixel() {
        pixelDisplayBuffer[y_cord][x_cord] = !pixelDisplayBuffer[y_cord][x_cord];
    }
    
    public static void pushPixelBuffer() {
        for (int y = 0; y < PIXELS; y++) {
            for (int x = 0; x < PIXELS; x++) {
                pixelDisplay[y][x] =pixelDisplayBuffer[y][x];
            }
        }
    }

    public static void clearPixelBuffer() {
        for (int y = 0; y < PIXELS; y++) {
            for (int x = 0; x < PIXELS; x++) {
                pixelDisplayBuffer[y][x] = false;
            }
        }
    }

    public static void clearPixelScreen() {
        clearPixelBuffer();
        pushPixelBuffer();
    }

    public static void setAllBuffer() {
        for (int y = 0; y < PIXELS; y++) {
            for (int x = 0; x < PIXELS; x++) {
                pixelDisplayBuffer[y][x] = true;
            }
        }
    }
    
    public static void setAllScreen() {
        setAllBuffer();
        pushPixelBuffer();
    }

    public static void savePixelValue() {
      savedValue = pixelDisplay[y_cord][x_cord] ? 255: 0;
  }

  // Only to be called by InfoModulPanel
    public static int getXValue() {
        return x_cord;
    }

  // Only to be called by InfoModulPanel
    public static int getYValue() {
        return y_cord;
    }
}