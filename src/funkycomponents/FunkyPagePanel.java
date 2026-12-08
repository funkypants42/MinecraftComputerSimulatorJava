package funkycomponents;

import java.awt.Rectangle;
import java.util.ArrayList;

import javax.swing.JComponent;
import javax.swing.JPanel;

import config.UIConstants;

public class FunkyPagePanel extends JPanel {

  private static final int PAGE_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH;
  private static final int PAGE_PANEL_HEIGHT = UIConstants.PAGE_PANEL_HEIGHT;
  private static final Rectangle size = new Rectangle(
    0,
    UIConstants.MENU_PANEL_HEIGHT,
    PAGE_PANEL_WIDTH,
    PAGE_PANEL_HEIGHT - UIConstants.MENU_PANEL_HEIGHT
  );

  private ArrayList<JComponent> pageList = new ArrayList<>();
  
  public FunkyPagePanel(String[] menuNames, JComponent[] pages) {

    if (menuNames.length != pages.length) throw new IllegalArgumentException("The amount of menuNames and pages must be the same");

    for (int i = 0; i < pages.length; i++) {
      pageList.add(pages[i]);
      pageList.get(i).setVisible(false);
      pageList.get(i).setBounds(size);
      this.add(pageList.get(i));
    }

    pageList.get(0).setVisible(true);

    FunkyMenu menuP = new FunkyMenu(menuNames, pageList, this);
    menuP.setBounds(0,0, PAGE_PANEL_WIDTH, UIConstants.MENU_PANEL_HEIGHT);
    this.add(menuP);

    this.setBackground(UIConstants.PRIMARY_COLOR_LIGHTER);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setLayout(null);
  }

  public void setVisible(FunkyPagePanel parent, int n) {
    for (int i = 0; i < parent.pageList.size(); i++) {
      parent.pageList.get(i).setVisible(false);
    }
    parent.pageList.get(n).setVisible(true);
  }
}
