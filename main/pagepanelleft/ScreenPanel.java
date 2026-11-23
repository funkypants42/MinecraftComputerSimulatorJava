package main.pagepanelleft;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import config.UIConstants;
import main.cpu.modules.PixelDisplay;
import main.cpu.modules.TextDisplay;

public class ScreenPanel extends JPanel {

  // Text Display
  private static final int TEXT_DISPLAY_HEIGHT = UIConstants.TEXT_DISPLAY_HEIGHT;

  // Pixel Display
  private static final int BORDER = UIConstants.MAIN_BORDER_THICKNESS;
  private static final int PIXELS = UIConstants.PIXELS; 
  private static final int PIXEL_SIZE = UIConstants.PIXEL_SIZE;
  private static final int GRID_SIZE = PIXELS * PIXEL_SIZE; 

  private final TextDisplay textDisplay;
  //private final TextDisplay pixelDisplay;

  public ScreenPanel(TextDisplay textDisplay) { //public ScreenPanel(TextDisplay textDisplay, TextDisplay pixelDisplay) {
    this.textDisplay = textDisplay;
    //this.pixelDisplay = pixelDisplay;

    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);

    textDisplay.reset();
    PixelDisplay.reset();
    //pixelDisplay.reset();
  }

  
  @Override protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g; 
    
    g2.setColor(Color.BLACK); 
    g2.fillRect(0, 0, getWidth(), getHeight());

    // ===== Text Display =====
      g2.setColor(Color.WHITE); 
      g2.setFont(UIConstants.PLAIN_12);
      g2.drawString(new String(textDisplay.getTextDisplay()), 1 + UIConstants.MAIN_BORDER_THICKNESS, TEXT_DISPLAY_HEIGHT - 4);

    // ===== Pixel Display =====
      // Grid
        g2.setColor(Color.DARK_GRAY);
        for (int i = 0; i <= PIXELS; i++) { 
          int p = BORDER + i * PIXEL_SIZE; 
          // horizontal 
            g2.drawLine(BORDER, p + TEXT_DISPLAY_HEIGHT, BORDER + GRID_SIZE, p + TEXT_DISPLAY_HEIGHT); 
          // vertical 
            g2.drawLine(p, BORDER + TEXT_DISPLAY_HEIGHT, p, BORDER + GRID_SIZE + TEXT_DISPLAY_HEIGHT); 
        } 

      // Pixels 
        g2.setColor(Color.WHITE); 
        for (int y = 0; y < PIXELS; y++) { 
          for (int x = 0; x < PIXELS; x++) { 
            if (PixelDisplay.getPixelDisplay()[y][x]) { 
              g2.fillRect(BORDER + x * PIXEL_SIZE, BORDER + (PIXELS - y - 1) * PIXEL_SIZE + TEXT_DISPLAY_HEIGHT, PIXEL_SIZE, PIXEL_SIZE ); 
            } 
          } 
        }
  }

  public void update() {
    repaint();
  }
}