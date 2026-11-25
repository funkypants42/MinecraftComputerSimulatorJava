package main.pagepanelleft;

import java.awt.Color;
import java.awt.Cursor;
import java.util.ArrayList;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import config.UIConstants;
import funkycomponents.FunkyLabel;
import main.cpu.modules.PixelDisplay;
import main.cpu.modules.RandomNumberGen;
import main.cpu.modules.TextDisplay;
import main.pagepanelright.ControllerPanel;
import util.LayoutUtil;

public class InfoModulPanel extends JPanel{

  private final JTextArea controller = new JTextArea();
  private final JTextArea pixelDisplayXY = new JTextArea();
  private final FunkyLabel random = new FunkyLabel("", SwingConstants.CENTER);
  private final FunkyLabel textDisplayCharPos = new FunkyLabel("", SwingConstants.CENTER);
  private final FunkyLabel textDisplayCharValue = new FunkyLabel("", SwingConstants.CENTER);
  private final TextDisplay textDisplay;
  private final PixelDisplay pixelDisplay;

  private static final int OFFSET_EDGE = 8;
  private static final int OFFSET_SPACE = 5;
  private static final int LABEL_WIDTH1n2 = UIConstants.PAGE_PANEL_WIDTH / 3;
  private static final int LABEL_WIDTH3 = UIConstants.PAGE_PANEL_WIDTH - LABEL_WIDTH1n2;
  private static final int LABEL_HEIGHT = 30;
  private static int CONTROLLER_AREA_HEIGHT;
  private static int CONTROLLER_AREA_WIDTH;
  private static int XY_LABEL_HEIGHT;
  private static int XY_LABEL_WIDTH;
  
  public InfoModulPanel(TextDisplay textDisplay, PixelDisplay pixelDisplay) {
    this.textDisplay = textDisplay;
    this.pixelDisplay = pixelDisplay;
    
    CONTROLLER_AREA_HEIGHT = 5 * this.getFontMetrics(UIConstants.PLAIN_10).getHeight() + 2 * UIConstants.BORDER_THICKNESS_BUTTON;
    CONTROLLER_AREA_WIDTH = this.getFontMetrics(UIConstants.PLAIN_10).stringWidth(" Controller 1: 00000000") + 2 * UIConstants.BORDER_THICKNESS_BUTTON;
    XY_LABEL_HEIGHT = 4 * this.getFontMetrics(UIConstants.PLAIN_10).getHeight() + 2 * UIConstants.BORDER_THICKNESS_BUTTON;
    XY_LABEL_WIDTH = this.getFontMetrics(UIConstants.PLAIN_10).stringWidth(" X value: 000") + 2 * UIConstants.BORDER_THICKNESS_BUTTON;

    ArrayList<JComponent> labelList = new ArrayList<>();






    JLabel test = new JLabel("<html>Texst color: <font color='red'>red ALL SPERTAE MODULES SHOULD BE BY THEM SELF SO THE CHAR POS AND VALUE IN SAME</font></html>"); 

      test.setBounds(0, 0, 1500,30);
      test.setForeground(Color.WHITE);
      
    JTextArea info = new JTextArea("What is needed here: \nRandom number genartor\nValue of the controller\nValue of all the internal value for the screen\nThe actual ACT memory");
    info.setBounds(500,500,230,140);

    this.add(info);
    this.add(test);





    // ========== Text area for the controller ==========
    controller.setForeground(Color.WHITE);
    controller.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
    controller.setBorder(UIConstants.BUTTON_BORDER);
    controller.setFont(UIConstants.PLAIN_10);
    controller.setFocusable(false);
    controller.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
    controller.setBounds(
      OFFSET_EDGE + 100,
      OFFSET_EDGE + 100,
      LABEL_WIDTH1n2,
      CONTROLLER_AREA_HEIGHT
    );
    this.add(controller);

    // ========== Text area for the X and Y coords ==========
    pixelDisplayXY.setForeground(Color.WHITE);
    pixelDisplayXY.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
    pixelDisplayXY.setBorder(UIConstants.BUTTON_BORDER);
    pixelDisplayXY.setFont(UIConstants.PLAIN_10);
    pixelDisplayXY.setFocusable(false);
    pixelDisplayXY.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
    pixelDisplayXY.setBounds(
      OFFSET_EDGE + OFFSET_SPACE + LABEL_WIDTH3,
      OFFSET_EDGE + 100,
      LABEL_WIDTH1n2,
      XY_LABEL_HEIGHT
    );
    this.add(pixelDisplayXY);

    // ========== Label for the controller ==========
    this.add(random);
    labelList.add(random);

    // ========== Label for the X and Y coords ==========
    this.add(textDisplayCharPos);
    labelList.add(textDisplayCharPos);

    // ========== Label for the X and Y coords ==========
    this.add(textDisplayCharValue);
    labelList.add(textDisplayCharValue);
    

    // Places all the labels correctly 
    LayoutUtil.layoutRow(
      this,labelList,
      OFFSET_EDGE,
      0,
      LABEL_HEIGHT,
      UIConstants.PAGE_PANEL_WIDTH,
      OFFSET_SPACE
    );

    update();

    // ========== Panel Configuration ==========
    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.LIGHTER_MAIN_COLOR);
  } 

  public void update() {
    // -- Update Controller Info --
    controller.setText(
      "\n Controller 1: " + String.format("%8s", Integer.toBinaryString(ControllerPanel.getC1())).replace(' ', '0') + 
      "\n Controller 2: " + String.format("%8s", Integer.toBinaryString(ControllerPanel.getC2())).replace(' ', '0') + 
      "\n Controller 3: " + String.format("%8s", Integer.toBinaryString(ControllerPanel.getC3())).replace(' ', '0')
    );
    
    // -- Update X and Y coords --
    pixelDisplayXY.setText("\n X-value: " + pixelDisplay.getXValue() + "\n Y-value: "+ pixelDisplay.getYValue());


    // -- Update Top row --
    random.setText("Next random number: " + RandomNumberGen.getCurrentNumber());

    textDisplayCharPos.setText("Char position: " + textDisplay.getCharPos());

    textDisplayCharValue.setText("Char value: " + textDisplay.getCharValue());
  }
}