package funkycomponents;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JComponent;
import javax.swing.JPanel;

import config.UIConstants;
import util.LayoutUtil;

public class FunkyMenu extends JPanel {

  private ArrayList<FunkyButton> menuButtons = new ArrayList<>();

  private static final int MENU_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH - 1;
  private static final int MENU_PANEL_HEIGHT = UIConstants.MENU_PANEL_HEIGHT;
  
  public FunkyMenu(String[] buttons, ArrayList<JComponent> pageList, FunkyPagePanel parent) {

    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.BORDER_COLOR);

    for (int i = 0; i < buttons.length; i++ ) {
    
      menuButtons.add(new FunkyButton(buttons[i]));
      menuButtons.get(i).addActionListener(new ActionListener() {
  
        public void actionPerformed(ActionEvent e){
          FunkyButton button = (FunkyButton)e.getSource();
          for (int j = 0; j < buttons.length; j++) {
            menuButtons.get(j).setBorder(UIConstants.BUTTON_BORDER);
          }
          button.setBorder(UIConstants.LARGER_BORDER);
          parent.setVisible(parent, menuButtons.indexOf(button));
        }
      });
      if (i == 0) menuButtons.get(i).setBorder(UIConstants.LARGER_BORDER);
      this.add(menuButtons.get(i));            
  }
    LayoutUtil.layoutRow(this, menuButtons, 0, 0,MENU_PANEL_HEIGHT,MENU_PANEL_WIDTH,0);
  }
}
