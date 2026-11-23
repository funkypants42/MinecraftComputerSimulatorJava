package main.cpu.modules;

public class PixelDisplay { 
 
  private static final int PIXELS = 128;

  private int x_cord = 0;
  private int y_cord = 0;
  private int savedValue = 0;

  private boolean[][] pixelDisplay = new boolean[PIXELS][PIXELS];
  private boolean[][] pixelDisplayBuffer = new boolean[PIXELS][PIXELS];

  
  public boolean[][] getPixelDisplay() {
    return pixelDisplay;
  }

  public int getXValue() {
    return x_cord;
  }

  public int getYValue() {
    return y_cord;
  }


  public void reset() {
      setX(0);
      setY(0);
      clearPixelScreen();
  }

  public int getValueAtPixel() {
    return savedValue;
  }

  public void setX(int value) {
    x_cord = value % PIXELS;
  }
  
  public void setY(int value) {
    y_cord = value % PIXELS;
  }
  
  public void setPixel() {
    pixelDisplayBuffer[y_cord][x_cord] = true;
  }
  
  public void clearPixel() {
    pixelDisplayBuffer[y_cord][x_cord] = false;
  }
  
  public void switchPixel() {
    pixelDisplayBuffer[y_cord][x_cord] = !pixelDisplayBuffer[y_cord][x_cord];
  }
  
  public void pushPixelBuffer() {
    for (int y = 0; y < PIXELS; y++) {
      for (int x = 0; x < PIXELS; x++) {
        pixelDisplay[y][x] =pixelDisplayBuffer[y][x];
      }
    }
  }

  public void clearPixelBuffer() {
    for (int y = 0; y < PIXELS; y++) {
      for (int x = 0; x < PIXELS; x++) {
        pixelDisplayBuffer[y][x] = false;
      }
    }
  }

  public void clearPixelScreen() {
    clearPixelBuffer();
    pushPixelBuffer();
  }

  public void setAllBuffer() {
    for (int y = 0; y < PIXELS; y++) {
      for (int x = 0; x < PIXELS; x++) {
        pixelDisplayBuffer[y][x] = true;
      }
    }
  }
  
  public void setAllScreen() {
    setAllBuffer();
    pushPixelBuffer();
  }

  public void savePixelValue() {
    savedValue = pixelDisplay[y_cord][x_cord] ? 255: 0;
  }
}
