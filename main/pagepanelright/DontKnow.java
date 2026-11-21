package main.pagepanelright;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.Timer;

import config.UIConstants;
import funkycomponents.FunkyBinaryFrameLoader;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyError;
import main.cpu.modules.PixelDisplay;
import main.pagepanelleft.ScreenPanel;

public class DontKnow extends JPanel implements ActionListener{
  
  private final Timer creditTimer;
  private final Timer animationTimer;
  private final FunkyButton hmmmm;
  private final FunkyButton crediButton;
  private final JTextArea crediText;
  private final JLabel clockSpeed;

  private int currentFrame;
  
  private static final int FILE_PANEL_HEIGHT = UIConstants.PAGE_PANEL_HEIGHT - UIConstants.MENU_PANEL_HEIGHT;
  private static final int FILE_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH;

  public DontKnow(ScreenPanel screenPanel) {

    // ========== Credit Button ==========
    crediButton = new FunkyButton("Credits");
    crediButton.setBounds(100,300,100,100);
    crediButton.addActionListener(this);
    this.add(crediButton);

    

    // ========== Credit Text ==========
    crediText = new JTextArea("--UI Design--\nFunkyPants42\n\n--Coding--\nFunkyPants42\n\n--MineFunk--\nFunkyPants42\n\n--Minecraft computer--\nFunkyPants42\n\n\t\t\n--Special Thanks--\nMattBattWings\nRick Astly\nHatsune Miku\nWalter White\n67");
    crediText.setBounds(0,0,FILE_PANEL_WIDTH, FILE_PANEL_HEIGHT);
    crediText.setVisible(false);
    crediText.setForeground(Color.WHITE);
    crediText.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
    this.add(crediText);



    // ========== hmmmm Button ==========
    hmmmm = new FunkyButton("???");
    hmmmm.setBounds(100, 100, 100, 100);
    hmmmm.addActionListener(this);
    this.add(hmmmm);
    
    

    // ========== Clock Speed Text ==========
    clockSpeed = new JLabel("Miku");
    this.add(clockSpeed);



    // ========== Credit Timer ==========
    creditTimer = new Timer(10000, e -> { 
      crediText.setVisible(false);
      ((Timer) e.getSource()).stop();
    });
  


    // ========== Animation Timer ==========
    String file = "assets\\frames7.bin";
    boolean[][][] frames = tryLoading(file);
    boolean[][] pixelDisplay = PixelDisplay.getPixelDisplay();  //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    currentFrame = 0;
    animationTimer = new Timer(33, e -> {
      if (frames.length == 0) return;
      for (int y = 0; y < 128; y++) {
        for (int x = 0; x < 128; x++) {
          pixelDisplay[127 - y][x] = frames[currentFrame][y][x];
        }
      }
      currentFrame = (currentFrame + 1) % frames.length;
      screenPanel.update();
    });
    


    // ========== Panel Configuration ==========
    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
  }


  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == crediButton) {
      crediText.setVisible(true);
      creditTimer.start();
    }
    else if (e.getSource() == hmmmm) {
      animationTimer.start();
    }
  }

  
  private boolean[][][] tryLoading(String file) {
    boolean[][][] frames;
    try {
      frames = new FunkyBinaryFrameLoader(file, 128, 128).getFrames();
    }
    catch (IOException e) {
      frames = new boolean[0][][];
      new FunkyError("File Error\n- Could not load file: " + file);
    }
    return frames;
  }
}