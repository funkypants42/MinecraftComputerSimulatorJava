package main.pagepanelright;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import config.UIConstants;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyError;
import funkycomponents.FunkyTextEditor;
import main.ComputerMain;
import main.FileSaveDialog;
import main.FileOpenDialog;
import main.assembler.Assembler;
import main.cpu.Runner;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;
import util.LayoutUtil;

public class FilePanel extends JPanel implements ActionListener {
  
  private ArrayList<FunkyButton> buttons = new ArrayList<>();
  public static FunkyTextEditor scrollPane;

  private final Runner runner;
  private final ActAddressTable actAddressTable;
  private final TextCharacterSet characterSet;

  public FilePanel(Runner runner, ActAddressTable actAddressTable, TextCharacterSet characterSet) {

    this.runner = runner;
    this.actAddressTable = actAddressTable;
    this.characterSet = characterSet;

    final int BUTTON_AREA_HEIGHT = 70;
    final int BUTTON_HEIGHT = 40;
    final int BUTTON_PADDING = 10;

    final int FILE_PANEL_HEIGHT = UIConstants.PAGE_PANEL_HEIGHT - UIConstants.MENU_PANEL_HEIGHT;

    final int CODE_AREA_WIDTH = UIConstants.PAGE_PANEL_WIDTH;
    final int CODE_AREA_HEIGHT = FILE_PANEL_HEIGHT - BUTTON_AREA_HEIGHT;


    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
    
    // ===== Text Editor Area =====
      scrollPane = new FunkyTextEditor();
      scrollPane.setBounds(0, 0, CODE_AREA_WIDTH, CODE_AREA_HEIGHT);
      this.add(scrollPane);


    // ===== Buttons =====
      buttons.add(new FunkyButton("Import file"));
      buttons.add(new FunkyButton("Save as"));
      buttons.add(new FunkyButton("Assebmble code"));

      LayoutUtil.layoutRow(this, buttons, CODE_AREA_HEIGHT + (BUTTON_AREA_HEIGHT - BUTTON_HEIGHT) / 2 , 0, BUTTON_HEIGHT,CODE_AREA_WIDTH,BUTTON_PADDING);
      for (FunkyButton b : buttons) {
        b.addActionListener(this);
        this.add(b);
      }
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == buttons.get(0)) {
      FileOpenDialog openDialog = new FileOpenDialog((JFrame) SwingUtilities.getWindowAncestor(this));
      openDialog.setVisible(true);
    } 
    else if (e.getSource() == buttons.get(1)) {
      FileSaveDialog saveDialog = new FileSaveDialog(
        (JFrame) SwingUtilities.getWindowAncestor(this),
        actAddressTable,
        characterSet
      );
      saveDialog.setVisible(true);
    } else if (e.getSource() == buttons.get(2)) {
      ComputerMain.textInTextArea = scrollPane.getText();
      Assembler as = new Assembler(
        ComputerMain.textInTextArea,
        actAddressTable,
        characterSet
      );
      if (as.getErrorHappend()) {
        new FunkyError((String) as.getErrorList());
      }
      else {
        // Save the compiled code
        ComputerMain.machineCode = String.join("\n", as.getMachineCode());
        runner.setCode(ComputerMain.machineCode);
      }
    }
  } 
}
