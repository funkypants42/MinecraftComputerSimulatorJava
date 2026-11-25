package funkycomponents;

import java.awt.Color;

import javax.swing.JLabel;

import config.UIConstants;

public class FunkyLabel extends JLabel{

  public FunkyLabel(String name, int placment) {
    super(name, placment);
    this.setForeground(Color.WHITE);
    this.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
    this.setBorder(UIConstants.BUTTON_BORDER);
    this.setFont(UIConstants.PLAIN_10);
    this.setOpaque(true);
  }

  public FunkyLabel(String name) {
    super(name);
    this.setForeground(Color.WHITE);
    this.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
    this.setBorder(UIConstants.BUTTON_BORDER);
    this.setFont(UIConstants.PLAIN_10);
    this.setOpaque(true);
  }
}
