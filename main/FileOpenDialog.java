package main;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import javax.imageio.ImageIO;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;

import config.UIConstants;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyError;
import funkycomponents.FunkyHeader;
import funkycomponents.FunkyScrollPane;
import main.pagepanelright.FilePanel;

public class FileOpenDialog extends JDialog {

  private JList<File> fileList;
  private DefaultListModel<File> model;

  private JTextField pathField;
  private JTextField fileNameField;

  private FunkyButton openButton;
  private FunkyButton cancelButton;
  private FunkyButton upButton;

  private File currentDirectory;

  private final int WIDTH = 750;
  private final int HEIGHT = 500;

  private final int HEADER_HEIGHT = UIConstants.HEADER_HEIGHT;
  private final int PADDING = 10;

  private final int TOP_BAR_H = 35;
  private final int BOTTOM_H = 70;

  private final ImageIcon folderIcon;
  private final ImageIcon fileIcon;
  private final ImageIcon minefunkIcon;
  private final ImageIcon videoFileIcon;
  private final ImageIcon soundFileIcon;

  private final Set<String> validExtensions = new HashSet<>(Arrays.asList("txt", "minefunk"));

  public FileOpenDialog(JFrame parent) {
    super(parent, "Open File", true);
    setUndecorated(true);
    setSize(WIDTH, HEIGHT);
    setLocationRelativeTo(parent);
    setLayout(null);
    getContentPane().setBackground(UIConstants.MAIN_BLUE);
    ((JComponent) getContentPane()).setBorder(UIConstants.MAIN_BORDER);


    folderIcon = loadIcon("assets/folder.png");
    fileIcon = loadIcon("assets/file.png");
    minefunkIcon = loadIcon("assets/mineFunk.png");
    videoFileIcon = loadIcon("assets/video.png");
    soundFileIcon = loadIcon("assets/sound.png");

    // ===== Header =====
    this.add(new FunkyHeader(this, WIDTH, "Open file"));

    // ===== Up button =====
    upButton = new FunkyButton("Up");
    upButton.setBounds(PADDING, HEADER_HEIGHT + PADDING, 60, TOP_BAR_H);
    upButton.addActionListener(e -> {
      if (currentDirectory != null && currentDirectory.getParentFile() != null) loadDirectory(currentDirectory.getParentFile());
    });
    this.add(upButton);

    // ===== Path field =====
    pathField = new JTextField();
    pathField.setEditable(false);
    pathField.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
    pathField.setForeground(Color.WHITE);
    pathField.setFont(UIConstants.PLAIN_12);
    pathField.setBorder(UIConstants.BUTTON_BORDER);
    pathField.setBounds(80, HEADER_HEIGHT + PADDING, WIDTH - 90, TOP_BAR_H);
    this.add(pathField);

    // ===== File list =====
    model = new DefaultListModel<>();
    fileList = new JList<>(model);
    fileList.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
    fileList.setFont(UIConstants.PLAIN_12);
    fileList.setForeground(Color.WHITE);
    fileList.setSelectionBackground(new Color(0, 120, 215));
    fileList.setSelectionForeground(Color.WHITE);
    fileList.setOpaque(true);
    fileList.setCellRenderer(new FileRenderer());
    fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    fileList.addListSelectionListener((ListSelectionEvent e) -> {
      if (!e.getValueIsAdjusting()) {
        File selected = fileList.getSelectedValue();
        if (selected != null && selected.isFile()) fileNameField.setText(selected.getName());
      }
    });
    fileList.addMouseListener(new MouseAdapter() {
      public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
          File selected = fileList.getSelectedValue();
          if (selected == null) return;
          if (selected.isDirectory()) loadDirectory(selected);
          else openSelectedFile();
        }
      }
    });
    
    
    // ===== ScrollPane =====
    FunkyScrollPane scrollPane = new FunkyScrollPane(fileList);
    scrollPane.setBounds(
      PADDING,
      HEADER_HEIGHT + TOP_BAR_H + (PADDING * 2),
      WIDTH - (PADDING * 2),
      HEIGHT - HEADER_HEIGHT - TOP_BAR_H - BOTTOM_H - (PADDING * 4)
    );
    this.add(scrollPane);

    // ===== Label =====
    JLabel label = new JLabel("File name:");
    label.setBounds(
      PADDING, 
      HEIGHT - BOTTOM_H + 10, 
      80, 
      25
    );
    label.setForeground(Color.WHITE);
    label.setFont(UIConstants.PLAIN_12);
    this.add(label);

    // ===== File name text field =====
    fileNameField = new JTextField();
    fileNameField.setBounds(100, HEIGHT - BOTTOM_H + 10, 300, 25);
    fileNameField.addActionListener(e -> openSelectedFile());
    fileNameField.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
    fileNameField.setFont(UIConstants.PLAIN_12);
    fileNameField.setForeground(Color.WHITE);
    fileNameField.setBorder(UIConstants.BUTTON_BORDER);
    fileNameField.setCaretColor(Color.WHITE);
    this.add(fileNameField);

    // ===== Open button =====
    openButton = new FunkyButton("Open");
    openButton.setBounds(WIDTH - 220, HEIGHT - BOTTOM_H + 10, 90, 30);
    openButton.addActionListener(e -> openSelectedFile());
    this.add(openButton);

    // ===== Cancel button =====
    cancelButton = new FunkyButton("Cancel");
    cancelButton.setBounds(WIDTH - 120, HEIGHT - BOTTOM_H + 10, 90, 30);
    cancelButton.addActionListener(e -> dispose());
    this.add(cancelButton);

    // Loads the files into the list 
    currentDirectory = new File(System.getProperty("user.dir"));
    loadDirectory(currentDirectory);
  }

  // Will open selected file
  private void openSelectedFile() {

    String name = fileNameField.getText().trim();
    if (name.isEmpty()) return;

    File file = new File(currentDirectory, name);

    if (!file.exists() || !file.isFile()) {
      new FunkyError(" File reading error:\n- File does not exist");
      return;
    }
    if (!isValidExtension(file)) {
      new FunkyError(" File reading error:\n- Invalid file type");
      return;
    }
    try {
      FilePanel.scrollPane.setText(Files.readString(file.toPath()));
    } catch (IOException ex) {
      new FunkyError(" File reading error:\n- Could not read file");
    }
    dispose();
  }

  // Loads list with all the files
  private void loadDirectory(File dir) {

    currentDirectory = dir;
    pathField.setText(" " + dir.getAbsolutePath());

    model.clear();

    File[] files = dir.listFiles();
    if (files == null) return;

    Arrays.sort(files, (a, b) -> {
      if (a.isDirectory() && !b.isDirectory()) return -1;
      if (!a.isDirectory() && b.isDirectory()) return 1;
      return a.getName().compareToIgnoreCase(b.getName());
    });

    for (File file : files) {
      if (file.isDirectory() || isValidExtension(file)) {
        model.addElement(file);
      }
    }
  }

  // Checks if the file type is correct
  private boolean isValidExtension(File file) {

    String name = file.getName().toLowerCase();
    int dot = name.lastIndexOf('.');
    if (dot == -1) return false;

    return validExtensions.contains(name.substring(dot + 1));
  }

  // Loads the icons
  private static ImageIcon loadIcon(String path) {
    File file = new File(path);

    if (!file.isFile()) {
      throw new IllegalStateException("Icon file not found: " + file.getAbsolutePath());
    }

    try {
      BufferedImage image = ImageIO.read(file);
      if (image == null) {
        throw new IllegalStateException("Invalid or unsupported image: " + file.getAbsolutePath());
      }
      return new ImageIcon(image);
    } 
    catch (IOException e) {
      throw new IllegalStateException("Could not read icon: " + file.getAbsolutePath(), e);
    }
  }

  // Will render the list correct
  private class FileRenderer extends DefaultListCellRenderer {

    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
      super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

      File file = (File) value;

      setText(file.getName());

      if (file.isDirectory()) {
        setIcon(folderIcon);
      } 
      else if (file.getName().toLowerCase().endsWith(".minefunk")) {
        setIcon(minefunkIcon);
      }
      else if (file.getName().toLowerCase().endsWith(".gif")) {
        setIcon(videoFileIcon);
      }
      else if (file.getName().toLowerCase().endsWith(".mp3")) {
        setIcon(soundFileIcon);
      }
      else {
        setIcon(fileIcon);
      }

      return this;
    }
  } 
}
