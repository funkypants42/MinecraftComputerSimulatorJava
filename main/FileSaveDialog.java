package main;

import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import config.UIConstants;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyDropBox;
import funkycomponents.FunkyError;
import funkycomponents.FunkyHeader;
import main.assembler.Assembler;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;
import main.pagepanelright.FilePanel;

public class FileSaveDialog extends JDialog {

  private final String[] FILE_TYPES = {
    "Schematic",
    "Text File (MineFunk)",
    "Text File (Machine Code)"
  };

  private final int PADDING_WIDTH = 10;
  private final int PADDING_HEIGHT = 40;
  private final int TEXT_WIDTH = 140;
  private final int BOX_WIDTH = 260;
  private final int BUTTON_WIDTH = 110;
  private final int BUTTON_HEIGHT = 28;

  private final int SAVE_WINDOW_WIDTH = 430;
  private final int SAVE_WINDOW_HEIGHT = 240;

  private File saveFolder = new File(System.getProperty("user.dir"));

  private final ActAddressTable actAddressTable;
  private final TextCharacterSet characterSet;

  public FileSaveDialog(
      JFrame parent,
      ActAddressTable actAddressTable,
      TextCharacterSet characterSet) {

    super(parent, "Save File", true);
    this.actAddressTable = actAddressTable;
    this.characterSet = characterSet;
    this.setUndecorated(true);
    this.setSize(SAVE_WINDOW_WIDTH, SAVE_WINDOW_HEIGHT);
    this.setLayout(null);
    this.setLocationRelativeTo(parent);
    this.getContentPane().setBackground(UIConstants.MAIN_BLUE);
    ((JComponent) getContentPane()).setBorder(UIConstants.MAIN_BORDER);


    // ===== Header =====
      this.add(new FunkyHeader(this, SAVE_WINDOW_WIDTH, "Save file"));

    // ===== Save as type label =====
      JLabel typeLabel = new JLabel("Save as type:");
      typeLabel.setBounds(PADDING_WIDTH, PADDING_HEIGHT, TEXT_WIDTH, 20);
      typeLabel.setForeground(Color.WHITE);
      typeLabel.setFont(UIConstants.PLAIN_12);
      this.add(typeLabel);

    // ===== Dropbox to choose file type =====
      FunkyDropBox<String> fileTypeChooser = new FunkyDropBox<>(FILE_TYPES);
      fileTypeChooser.setBounds(150, PADDING_HEIGHT - 2, BOX_WIDTH, 25);
      fileTypeChooser.setFont(UIConstants.PLAIN_12);
      this.add(fileTypeChooser);

    // ===== File name label =====
      JLabel nameLabel = new JLabel("File name:");
      nameLabel.setBounds(PADDING_WIDTH, 80, TEXT_WIDTH, 20);
      nameLabel.setForeground(Color.WHITE);
      nameLabel.setFont(UIConstants.PLAIN_12);
      this.add(nameLabel);

    // ===== Text field to choose name of file =====
      JTextField nameField = new JTextField();
      nameField.setBounds(150, 78, BOX_WIDTH, 24);
      nameField.setForeground(Color.WHITE);
      nameField.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
      nameField.setBorder(UIConstants.BUTTON_BORDER);
      nameField.setFont(UIConstants.PLAIN_12);
      nameField.setCaretColor(Color.WHITE);
      this.add(nameField);

    // ===== Folder =====
      JLabel folderTitle = new JLabel("Folder:");
      folderTitle.setBounds(PADDING_WIDTH, 118, TEXT_WIDTH, 20);
      folderTitle.setForeground(Color.WHITE);
      folderTitle.setFont(UIConstants.PLAIN_12);
      this.add(folderTitle);

    // ===== =====
    JLabel folderLabel = new JLabel(shortenPath(saveFolder.getAbsolutePath()));
    folderLabel.setBounds(150, 118, 260, 20);
    folderLabel.setForeground(Color.WHITE);
    folderLabel.setFont(UIConstants.PLAIN_10);
    this.add(folderLabel);

    // ===== Browse button =====
    FunkyButton browseButton = new FunkyButton("Browse");
    browseButton.setBounds(300, 145, BUTTON_WIDTH, BUTTON_HEIGHT);

    browseButton.addActionListener(e -> {

      JFileChooser chooser = new JFileChooser(saveFolder);
      chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
      chooser.setDialogTitle("Choose Save Folder");

      int result = chooser.showOpenDialog(this);

      if (result == JFileChooser.APPROVE_OPTION) {
        saveFolder = chooser.getSelectedFile();
        folderLabel.setText(shortenPath(saveFolder.getAbsolutePath()));
      }
    });

    this.add(browseButton);

    // ===== Save button =====
    FunkyButton saveButton = new FunkyButton("Save");
    saveButton.setBounds(70, 180, BUTTON_WIDTH, BUTTON_HEIGHT);
    saveButton.addActionListener(e -> {

      String filename = nameField.getText().trim();
      if (filename.isEmpty()) {
        new FunkyError("Please enter a file name.");
        return;
      }
      if (!isValidFileName(filename)) {
        new FunkyError("Invalid file name.");
        return;
      }

      String fileType = ((String) fileTypeChooser.getSelectedItem()).trim();

      ComputerMain.textInTextArea = FilePanel.scrollPane.getText();
      Assembler as = new Assembler(ComputerMain.textInTextArea, actAddressTable, characterSet);

      File outputFile = getOutputFile(filename, fileType);

      if (outputFile == null) {
        new FunkyError("Invalid file type.");
        return;
      }

      if (outputFile.exists()) {
        new FunkyError("A file with that name already exists.");
        return;
      }

      switch (fileType) {

        case "Schematic":

          if (as.getErrorHappend()) {
            new FunkyError("Code must be error free.");
            return;
          }

          new FunkyError("Schematic export not finished yet.");
          return;

        case "Text File (MineFunk)":
          writeFile(outputFile, ComputerMain.textInTextArea);
          break;

        case "Text File (Machine Code)":

          if (as.getErrorHappend()) {
            new FunkyError("Code must be error free.");
            return;
          }

          writeFile(outputFile, ComputerMain.machineCode);
          break;
      }

      this.dispose();
    });
    this.add(saveButton);

    // ===== Cancel button =====
      FunkyButton cancelButton = new FunkyButton("Cancel");
      cancelButton.setBounds(230, 180, BUTTON_WIDTH, BUTTON_HEIGHT);
      cancelButton.addActionListener(e -> this.dispose());
      this.add(cancelButton);
  }

  // ======================================================
  // CREATE OUTPUT FILE
  // ======================================================
  private File getOutputFile(String name, String type) {

    switch (type) {

      case "Text File (MineFunk)":
        return new File(saveFolder, name + ".minefunk");

      case "Text File (Machine Code)":
        return new File(saveFolder, name + ".txt");

      case "Schematic":
        return new File(saveFolder, name + ".schematic");
    }

    return null;
  }

  // ======================================================
  // WRITE FILE
  // ======================================================
  private void writeFile(File file, String content) {

    try (FileWriter writer = new FileWriter(file)) {
      writer.write(content);
    }
    catch (IOException error) {
      new FunkyError("Could not write file.");
    }
  }

  // ======================================================
  // FILE NAME CHECK
  // ======================================================
  private boolean isValidFileName(String name) {
    return !name.matches(".*[\\\\/:*?\"<>|].*");
  }

  // ======================================================
  // SHORT PATH
  // ======================================================
  private String shortenPath(String path) {

    if (path.length() <= 32) return path;

    return "..." + path.substring(path.length() - 29);
  }
}