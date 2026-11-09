package main.pagepanelright;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import config.UIConstants;
import funkycomponents.FunkyButton;

public class DontKnow extends JPanel implements ActionListener{


  // !Replace with FunkyClock
  Timer t = new Timer(10000, e -> { 

      crediText.setVisible(false);
      ((Timer) e.getSource()).stop();

  });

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

  public DontKnow() {

      this.setLayout(null);
      this.setBorder(UIConstants.MAIN_BORDER);
      this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);

      crediButton.setBounds(100,300,100,100);
      crediButton.addActionListener(this);

      crediText.setBounds(0,0,FILE_PANEL_WIDTH, FILE_PANEL_HEIGHT);
      crediText.setVisible(false);
      crediText.setForeground(Color.WHITE);
      crediText.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
      


      this.add(crediButton);
      this.add(crediText);
      this.add(clockSpeed);

      
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    crediText.setVisible(true);
    t.start();
  }
}