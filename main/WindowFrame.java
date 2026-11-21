package main;

import javax.swing.JFrame;
import javax.swing.JComponent;

import config.UIConstants;
import funkycomponents.FunkyHeader;
import funkycomponents.FunkyPagePanel;
import main.cpu.Runner;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;
import main.pagepanelleft.InfoModulPanel;
import main.pagepanelleft.InfoPanel;
import main.pagepanelleft.ScreenPanel;
import main.pagepanelright.ControllerPanel;
import main.pagepanelright.DontKnow;
import main.pagepanelright.FilePanel;

public class WindowFrame extends JFrame {
  
  public WindowFrame(ActAddressTable addresses, TextCharacterSet characters) {
    
    final Runner runner = new Runner(addresses, characters);

    final int WINDOW_WIDTH = UIConstants.OFFSET_EDGE * 2 + UIConstants.OFFSET_SPACE + 2 * UIConstants.PAGE_PANEL_WIDTH;
    final int WINDOW_HEIGHT = UIConstants.OFFSET_EDGE * 2 + UIConstants.PAGE_PANEL_HEIGHT + UIConstants.HEADER_HEIGHT + UIConstants.BUTTON_PANEL_HEIGHT + UIConstants.OFFSET_SPACE;

    // ========== Left Page Panel ==========
    InfoPanel infoPanel = new InfoPanel(runner);
    ScreenPanel screenPanel = new ScreenPanel(runner.getTextDisplay());
    InfoModulPanel infoModulPanel = new InfoModulPanel(runner.getTextDisplay());

    FunkyPagePanel leftP = new FunkyPagePanel(
      new String[] {
        "Screen",
        "Computer info",
        "Module's info"
      },
      new JComponent[] {
        screenPanel,
        infoPanel,
        infoModulPanel
      }
    );
    leftP.setBounds(
      UIConstants.OFFSET_EDGE,
      UIConstants.OFFSET_EDGE + UIConstants.HEADER_HEIGHT,
      UIConstants.PAGE_PANEL_WIDTH,
      UIConstants.PAGE_PANEL_HEIGHT
    );
    this.add(leftP);



    // ========== Right Page Panel ==========
    FilePanel filePanel = new FilePanel(runner, addresses, characters);
    ControllerPanel controllerPanel = new ControllerPanel(infoModulPanel);
    DontKnow dontKnow = new DontKnow(screenPanel);
    FunkyPagePanel rightP = new FunkyPagePanel(
      new String[] {
        "File",
        "Controller",
        "I dont know"
      },
      new JComponent[] {
        filePanel,
        controllerPanel,
        dontKnow
      }
    );
    rightP.setBounds(
      UIConstants.PAGE_PANEL_WIDTH + UIConstants.OFFSET_EDGE + UIConstants.OFFSET_SPACE,
      UIConstants.OFFSET_EDGE + UIConstants.HEADER_HEIGHT,
      UIConstants.PAGE_PANEL_WIDTH,
      UIConstants.PAGE_PANEL_HEIGHT
    );
    this.add(rightP);



    // ========== Button Panel ==========
    ButtonPanel buttonP = new ButtonPanel(runner, infoPanel, infoModulPanel, screenPanel);
    buttonP.setBounds(
      UIConstants.OFFSET_EDGE,
      WINDOW_HEIGHT - UIConstants.BUTTON_PANEL_HEIGHT - UIConstants.OFFSET_EDGE,
      UIConstants.BUTTON_PANEL_WIDTH,
      UIConstants. BUTTON_PANEL_HEIGHT
    );
    this.add(buttonP);



    // ========== Window Configuration ==========
    this.setUndecorated(true);
    this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    this.setLayout(null);
    this.getContentPane().setBackground(UIConstants.MAIN_BLUE);
    this.setLocationRelativeTo(null);
    ((JComponent) getContentPane()).setBorder(UIConstants.MAIN_BORDER);
    this.add(new FunkyHeader(this, WINDOW_WIDTH, "Funky's Minecraft Computer Simulator"));
    this.setVisible(true);
  }
}