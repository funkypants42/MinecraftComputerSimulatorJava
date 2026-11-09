package main;

import javax.swing.JFrame;
import javax.swing.JComponent;
import javax.swing.Timer;

import config.UIConstants;
import funkycomponents.FunkyHeader;
import funkycomponents.FunkyPagePanel;
import main.cpu.Runner;
import main.cpu.modules.PixelDisplay;
import main.pagepanelleft.InfoModulPanel;
import main.pagepanelleft.InfoPanel;
import main.pagepanelleft.ScreenPanel;
import main.pagepanelright.ControllerPanel;
import main.pagepanelright.DontKnow;
import main.pagepanelright.FilePanel;

public class WindowFrame extends JFrame{
  
  public static String file = "frames7.bin";
  private int currentFrame = 0;

  private final Runner runner = new Runner();

  public WindowFrame() {

    boolean[][][] frames = new BinaryFrameLoader().frames;

    final int WINDOW_WIDTH = UIConstants.OFFSET_EDGE * 2 + UIConstants.OFFSET_SPACE + 2 * UIConstants.PAGE_PANEL_WIDTH;
    final int WINDOW_HEIGHT = UIConstants.OFFSET_EDGE * 2 + UIConstants.PAGE_PANEL_HEIGHT + UIConstants.HEADER_HEIGHT + UIConstants.BUTTON_PANEL_HEIGHT + UIConstants.OFFSET_SPACE;    
  
    this.setUndecorated(true);
    this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    this.setLayout(null);
    this.getContentPane().setBackground(UIConstants.MAIN_BLUE);
    this.setLocationRelativeTo(null);
    ((JComponent) getContentPane()).setBorder(UIConstants.MAIN_BORDER);

    // ===== Button Panel =====
      InfoPanel infoPanel = new InfoPanel(runner);
      ButtonPanel buttonP = new ButtonPanel(runner, infoPanel);
      buttonP.setBounds(
        UIConstants.OFFSET_EDGE,
        WINDOW_HEIGHT - UIConstants.BUTTON_PANEL_HEIGHT - UIConstants.OFFSET_EDGE, 
        UIConstants.BUTTON_PANEL_WIDTH, 
        UIConstants. BUTTON_PANEL_HEIGHT
      );
      this.add(buttonP);


    // ===== Left Page Panel =====    
      FunkyPagePanel leftP = new FunkyPagePanel(new String[]{"Screen", "Info com", "Info moduls"}, new JComponent[]{new ScreenPanel(), infoPanel, new InfoModulPanel()});
      leftP.setBounds(
        UIConstants.OFFSET_EDGE, 
        UIConstants.OFFSET_EDGE + UIConstants.HEADER_HEIGHT, 
        UIConstants.PAGE_PANEL_WIDTH, 
        UIConstants.PAGE_PANEL_HEIGHT
      );
      this.add(leftP);


    // --- Right Page Panel ---        
      FunkyPagePanel rightP = new FunkyPagePanel(new String[]{"File", "Controller", "I dont know"}, new JComponent[]{new FilePanel(runner), new ControllerPanel(), new DontKnow()});
      rightP.setBounds(
        UIConstants.PAGE_PANEL_WIDTH + UIConstants.OFFSET_EDGE + UIConstants.OFFSET_SPACE, 
        UIConstants.OFFSET_EDGE + UIConstants.HEADER_HEIGHT, 
        UIConstants.PAGE_PANEL_WIDTH, 
        UIConstants.PAGE_PANEL_HEIGHT
      );
      this.add(rightP);


    // --- Header ---
      this.add(new FunkyHeader(this, WINDOW_WIDTH, "Funky's Minecraft Computer Simulator"));

    this.setVisible(true);
    Timer t = new Timer(33, e -> {
        if (frames.length == 0) {
            return;
        }

        // Copy frame into pixelDisplay
        boolean[][] pixelDisplay = PixelDisplay.getPixelDisplay();
        for (int y = 0; y < 128; y++) {
            for (int x = 0; x < 128; x++) {
                pixelDisplay[127 - y][x] = frames[currentFrame][y][x];
            }
        }

        currentFrame = (currentFrame + 1) % frames.length;
        ScreenPanel.update();
    });
    //t.start();
  }
}