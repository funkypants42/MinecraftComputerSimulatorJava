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
import funkycomponents.FunkyError;
import funkycomponents.FunkyBinaryFrameLoader;
import funkycomponents.FunkyButton;
import main.ComputerMain;
import main.cpu.modules.PixelDisplay;
import main.pagepanelleft.ScreenPanel;

public class DontKnow extends JPanel implements ActionListener{

  private static String file = "assets\\frames7.bin";
  private int currentFrame = 0;
  private boolean[][][] frames;
  private final ScreenPanel screenPanel;
  private final Timer t2;


  // !Replace with FunkyClock
  Timer t1 = new Timer(10000, e -> { 
    crediText.setVisible(false);
    ((Timer) e.getSource()).stop();
  });

  private FunkyButton hmmmm = new FunkyButton("???");
  private static FunkyButton crediButton = new FunkyButton("Credits");
  private static JTextArea crediText = new JTextArea("--UI Design--\nFunkyPants42\n\n--Coding--\nFunkyPants42\n\n--MineFunk--\nFunkyPants42\n\n--Minecraft computer--\nFunkyPants42\n\n\t\t\n--Special Thanks--\nMattBattWings\nRick Astly\nHatsune Miku\nWalter White\n67");
  private static JLabel clockSpeed = new JLabel("Miku");
  // TODO: Secrets
      // BAD APPLE
      // Rainbow
  // TODO: Links
      // Github with computer
      // Rick roll
  // TODO: Credits
      // UI
      // Coding
      // MineFunk
      // Actual computer in minecraft
      // Bad Apple
      // Bee movie gif
      // Spining fish gif
      // Nyan cat
      // Never gonna giva you up
      // We can finnaly be bees
      // Guees who is finally getting his powers. Are you sure? Pretty sure, threw a trashbag, into space, at work
  // TODO: The instruction for the computer and mineFunk
  
  private static final int FILE_PANEL_HEIGHT = UIConstants.PAGE_PANEL_HEIGHT - UIConstants.MENU_PANEL_HEIGHT;
  private static final int FILE_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH;

  public DontKnow(ScreenPanel screenPanel) {
      this.screenPanel = screenPanel;
      try {
        frames = new FunkyBinaryFrameLoader(file, 128, 128).getFrames();
      }
      catch (IOException e) {
        frames = new boolean[0][][];
        new FunkyError("Could not load file");
      }

      this.t2 = new Timer(33, e -> {
        if (frames.length == 0) return;

        boolean[][] pixelDisplay = PixelDisplay.getPixelDisplay();
        for (int y = 0; y < 128; y++) {
          for (int x = 0; x < 128; x++) {
            pixelDisplay[127 - y][x] = frames[currentFrame][y][x];
          }
        }

        currentFrame = (currentFrame + 1) % frames.length;
        this.screenPanel.update();
      });

      this.setLayout(null);
      this.setBorder(UIConstants.MAIN_BORDER);
      this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);

      crediButton.setBounds(100,300,100,100);
      crediButton.addActionListener(this);

      crediText.setBounds(0,0,FILE_PANEL_WIDTH, FILE_PANEL_HEIGHT);
      crediText.setVisible(false);
      crediText.setForeground(Color.WHITE);
      crediText.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
      
      
      hmmmm.setBounds(100, 100, 100, 100);
      hmmmm.addActionListener(this);
      this.add(hmmmm);
    
      this.add(crediButton);
      this.add(crediText);
      this.add(clockSpeed);     
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == crediButton) {
      crediText.setVisible(true);
      t1.start();
      for (int i = 0; i < frames.length; i++) {
        System.out.println(ComputerMain.highLigter.get(i));
      }
    }
    else if (e.getSource() == hmmmm) {
      t2.start();
    }
  }
}