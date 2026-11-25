package funkycomponents;

import java.awt.Color;

import javax.swing.DefaultListModel;
import javax.swing.JList;

import config.UIConstants;

public class FunkyList<E> extends JList<E>{

  public FunkyList(DefaultListModel<E> model) {

    super(model);
    this.setBackground(UIConstants.LIGHTER_MAIN_COLOR);
    this.setFont(UIConstants.PLAIN_12);
    this.setForeground(Color.WHITE);
    this.setSelectionBackground(new Color(0, 120, 215));
    this.setSelectionForeground(Color.WHITE);
    this.setOpaque(true);
  }
}
