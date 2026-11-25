package funkycomponents;

import java.awt.Color;

import javax.swing.DefaultListModel;
import javax.swing.JList;

import config.UIConstants;

public class FunkyList<E> extends JList<E>{

  public FunkyList(DefaultListModel<E> model) {

    super(model);
    this.setBackground(UIConstants.PRIMARY_COLOR_LIGHTER);
    this.setFont(UIConstants.PLAIN_12);
    this.setForeground(Color.WHITE);
    this.setSelectionBackground(UIConstants.PRIMARY_COLOR_HIGHLIGHT);
    this.setSelectionForeground(Color.WHITE);
    this.setOpaque(true);
  }
}
