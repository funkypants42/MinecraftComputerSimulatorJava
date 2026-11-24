package main.pagepanelleft;

import java.awt.Color;
import java.awt.Cursor;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import config.UIConstants;
import main.ComputerMain;
import main.cpu.Runner;
import main.isa.ComputerSpec;

public class InfoPanel extends JPanel{

  private final JTextArea registers = new JTextArea();
  private final JTextArea memory = new JTextArea();
  private final JTextArea stack = new JTextArea();
  private final JLabel labelPC = new JLabel("", SwingConstants.CENTER);
  private final JLabel labelCFlag = new JLabel("", SwingConstants.CENTER);
  private final JLabel labelZFlag = new JLabel("", SwingConstants.CENTER);
  private final JLabel clockSpeed = new JLabel("", SwingConstants.CENTER);
  private final JLabel overFlowHappend = new JLabel("", SwingConstants.CENTER);
  private final JLabel underFlowHappend = new JLabel("", SwingConstants.CENTER);

  // UI heights and widths
  private static final int INFO_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH;

  private static final int OFFSET_EDGE = 8;
  private static final int OFFSET_SPACE = 5;

  private static final int LABEL_HEIGHT = 30;

  private static final int REGISTER_AREA_WIDTH = 160;
  private static final int REGISTER_AREA_HEIGHT = 140;

  private static final int MEMORY_AREA_WIDTH = 450;
  private static final int MEMORY_AREA_HEIGHT = 345;

  private static final int STACK_AREA_WIDTH = INFO_PANEL_WIDTH - REGISTER_AREA_WIDTH - 2 * OFFSET_EDGE - OFFSET_SPACE;
  private static final int STACK_AREA_HEIGHT = REGISTER_AREA_HEIGHT - 3 * LABEL_HEIGHT - 2 * OFFSET_SPACE + UIConstants.BUTTON_BORDER_THICKNESS;

  private static final int LABEL_SMALL_WIDTH = (INFO_PANEL_WIDTH - REGISTER_AREA_WIDTH) / 3; 
  private static final int LABEL_LARGE_WIDTH = INFO_PANEL_WIDTH - REGISTER_AREA_WIDTH - LABEL_SMALL_WIDTH - 2* OFFSET_EDGE - 2 * OFFSET_SPACE;
  
  private final Runner runner;

  public InfoPanel(Runner runner) {

    this.runner = runner;

    // --- Text area for registers ---
      registers.setForeground(Color.WHITE);
      registers.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      registers.setBorder(UIConstants.BUTTON_BORDER);
      registers.setFont(UIConstants.PLAIN_11);
      registers.setFocusable(false);
      registers.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
      registers.setBounds(
        OFFSET_EDGE,
        OFFSET_EDGE,
        REGISTER_AREA_WIDTH,
        REGISTER_AREA_HEIGHT
      );
      this.add(registers);

    // --- Text area for the memory ---
      memory.setForeground(Color.WHITE);
      memory.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      memory.setBorder(UIConstants.BUTTON_BORDER);
      memory.setFont(UIConstants.PLAIN_9);
      memory.setFocusable(false);
      memory.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
      memory.setBounds(
        OFFSET_EDGE,
        REGISTER_AREA_HEIGHT + OFFSET_EDGE + OFFSET_SPACE, 
        MEMORY_AREA_WIDTH,
        MEMORY_AREA_HEIGHT
      );
      this.add(memory);

    // --- Text area for the stack ---
      stack.setForeground(Color.WHITE);
      stack.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      stack.setBorder(UIConstants.BUTTON_BORDER);
      stack.setFont(UIConstants.PLAIN_7);
      stack.setFocusable(false);
      stack.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
      stack.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + OFFSET_SPACE,
        LABEL_HEIGHT * 3 + OFFSET_EDGE + OFFSET_SPACE * 2 - UIConstants.BUTTON_BORDER_THICKNESS, 
        STACK_AREA_WIDTH,
        STACK_AREA_HEIGHT
      );
      this.add(stack);
    
    // --- Label for the program counter ---
      labelPC.setForeground(Color.WHITE);
      labelPC.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      labelPC.setOpaque(true);
      labelPC.setBorder(UIConstants.BUTTON_BORDER);
      labelPC.setFont(UIConstants.PLAIN_12);
      labelPC.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + OFFSET_SPACE, 
        OFFSET_EDGE, 
        LABEL_SMALL_WIDTH,
        LABEL_HEIGHT
      );
      this.add(labelPC);

    // --- Label for the C flag ---
      labelCFlag.setForeground(Color.WHITE);
      labelCFlag.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      labelCFlag.setOpaque(true);
      labelCFlag.setBorder(UIConstants.BUTTON_BORDER);
      labelCFlag.setFont(UIConstants.PLAIN_10);
      labelCFlag.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + OFFSET_SPACE,
        LABEL_HEIGHT + OFFSET_EDGE + OFFSET_SPACE,
        LABEL_SMALL_WIDTH,
        LABEL_HEIGHT
      );
      this.add(labelCFlag);

      // --- Label for the Z flag ---
      labelZFlag.setForeground(Color.WHITE);
      labelZFlag.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      labelZFlag.setOpaque(true);
      labelZFlag.setBorder(UIConstants.BUTTON_BORDER);
      labelZFlag.setFont(UIConstants.PLAIN_10);
      labelZFlag.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + OFFSET_SPACE,
        LABEL_HEIGHT + OFFSET_EDGE + OFFSET_SPACE + LABEL_HEIGHT - UIConstants.BUTTON_BORDER_THICKNESS,
        LABEL_SMALL_WIDTH,
        LABEL_HEIGHT
      );
      this.add(labelZFlag);

    // --- Label for the clock speed ---
      clockSpeed.setForeground(Color.WHITE);
      clockSpeed.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      clockSpeed.setOpaque(true);
      clockSpeed.setBorder(UIConstants.BUTTON_BORDER);
      clockSpeed.setFont(UIConstants.PLAIN_10);
      clockSpeed.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + 2* OFFSET_SPACE + LABEL_SMALL_WIDTH,
        OFFSET_EDGE,
        LABEL_LARGE_WIDTH,
        LABEL_HEIGHT
      );
      this.add(clockSpeed);
    
    // --- Label for if overflow happend on call stack ---
      overFlowHappend.setForeground(Color.WHITE);
      overFlowHappend.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      overFlowHappend.setOpaque(true);
      overFlowHappend.setBorder(UIConstants.BUTTON_BORDER);
      overFlowHappend.setFont(UIConstants.PLAIN_10);
      overFlowHappend.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + 2* OFFSET_SPACE + LABEL_SMALL_WIDTH,
        LABEL_HEIGHT + OFFSET_EDGE + OFFSET_SPACE,
        LABEL_LARGE_WIDTH,
        LABEL_HEIGHT
      );
      this.add(overFlowHappend);

    // --- Label for if underflow happend on call stack r---
      underFlowHappend.setForeground(Color.WHITE);
      underFlowHappend.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      underFlowHappend.setOpaque(true);
      underFlowHappend.setBorder(UIConstants.BUTTON_BORDER);
      underFlowHappend.setFont(UIConstants.PLAIN_10);
      underFlowHappend.setBounds(
        REGISTER_AREA_WIDTH + OFFSET_EDGE + 2* OFFSET_SPACE + LABEL_SMALL_WIDTH,
        LABEL_HEIGHT * 2 + OFFSET_EDGE + OFFSET_SPACE - UIConstants.BUTTON_BORDER_THICKNESS,
        LABEL_LARGE_WIDTH,
        LABEL_HEIGHT
      );
      this.add(underFlowHappend);
    
    update();

    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
  }

  private String intoHex(int value) {
    return String.format("%02X", value);
  }

  public void update() {
  
    // -- Update Registers --
    StringBuilder registerText = new StringBuilder();

    for (int i = 0; i < ComputerSpec.REGISTER_COUNT; i++) {
      if (i % 2 == 0) registerText.append("\n  ");
      String spacing = i < 10 ? " " : "";
      registerText
        .append("r")
        .append(i)
        .append(": ")
        .append(spacing)
        .append(intoHex(runner.getRegister("r" + i)))
        .append("  ");
    }
    registers.setText(registerText.toString());

    // -- Update Memory --
    StringBuilder memoryText = new StringBuilder();
    for (int i = 0; i < ComputerSpec.MEMORY_SIZE; i++) {
      if (i % 8 == 0) memoryText.append("\n  ");
      memoryText
        .append(intoHex(i))
        .append(": ")
        .append(intoHex(runner.getMemory(i)))
        .append("  ");
    }
    memory.setText(memoryText.toString());

    // -- Update PC --
    if (runner.getPC() <= ComputerMain.machineCode.length()){
      //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
      System.out.println(ComputerMain.machineCode.length());
     labelPC.setText("PC: " + runner.getPC());
  }
    else labelPC.setText("PC: " + (runner.getPC() - ComputerMain.machineCode.length() - 1));

    // -- Update Flags --
    labelCFlag.setText("C-Flag: " + runner.getFlagC());
    labelZFlag.setText("Z-Flag: " + runner.getFlagZ());

    // -- Update Stack --'
    stack.setText("\n Stack: " + runner.getStack().toString());

    // -- Update ClockSpeed --
      //clockSpeed.setText("Delay: " + ButtonPanel.clockTimer.getDelay() / 1000.0 + " seconds");

    // -- Update Over/Under-Flow --
    overFlowHappend.setText("Overflow happend: " + runner.getOverFlow());
    underFlowHappend.setText("Underflow happend: " + runner.getUnderFlow());
  }
}
