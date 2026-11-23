package main;

import javax.swing.JComponent;
import javax.swing.JFrame;

import config.UIConstants;
import funkycomponents.FunkyHeader;
import funkycomponents.FunkyPagePanel;
import main.cpu.Runner;
import main.cpu.modules.TextDisplay;
import main.cpu.modules.PixelDisplay;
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

    //final TextDisplay textDisplay = new TextDisplay();
    //final PixelDisplay pixelDisplay = new PixelDisplay();


    // ========== Left Page Panel ==========
    ScreenPanel screenPanel = new ScreenPanel(characters);
    final Runner runner = new Runner(addresses, characters, screenPanel.getTextDisplay(), screenPanel.getPixelDisplay());
    InfoPanel infoPanel = new InfoPanel(runner);
    InfoModulPanel infoModulPanel = new InfoModulPanel(screenPanel.getTextDisplay(), screenPanel.getPixelDisplay());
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
    DontKnow dontKnow = new DontKnow(screenPanel, screenPanel.getPixelDisplay());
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
      UIConstants.WINDOW_HEIGHT - UIConstants.BUTTON_PANEL_HEIGHT - UIConstants.OFFSET_EDGE,
      UIConstants.BUTTON_PANEL_WIDTH,
      UIConstants. BUTTON_PANEL_HEIGHT
    );
    this.add(buttonP);



    // ========== Window Configuration ==========
    this.setUndecorated(true);
    this.setSize(UIConstants.WINDOW_WIDTH, UIConstants.WINDOW_HEIGHT);
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    this.setLayout(null);
    this.getContentPane().setBackground(UIConstants.MAIN_BLUE);
    this.setLocationRelativeTo(null);
    ((JComponent) getContentPane()).setBorder(UIConstants.MAIN_BORDER);
    this.add(new FunkyHeader(this, UIConstants.WINDOW_WIDTH, "Funky's Minecraft Computer Simulator"));
    this.setVisible(true);
  }
}