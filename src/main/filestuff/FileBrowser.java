package main.filestuff;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileSystemView;

public class FileBrowser {

    private JFrame frame;
    private JList<File> fileList;
    private DefaultListModel<File> model;
    private JTextField pathField;

    private File currentDirectory;

    public FileBrowser() {

        frame = new JFrame("Custom File Browser");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        pathField = new JTextField();
        pathField.setEditable(false);
        frame.add(pathField, BorderLayout.NORTH);

        model = new DefaultListModel<>();
        fileList = new JList<>(model);

        fileList.setCellRenderer(new FileRenderer());

        frame.add(new JScrollPane(fileList), BorderLayout.CENTER);

        fileList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    File selected = fileList.getSelectedValue();

                    if (selected.isDirectory()) {
                        loadDirectory(selected);
                    } else {
                        System.out.println("Selected file: " + selected.getAbsolutePath());
                    }
                }
            }
        });

        currentDirectory = new File(System.getProperty("user.home"));
        loadDirectory(currentDirectory);

        frame.setVisible(true);
    }

    private void loadDirectory(File dir) {

        currentDirectory = dir;
        pathField.setText(dir.getAbsolutePath());

        model.clear();

        if (dir.getParentFile() != null) {
            model.addElement(dir.getParentFile());
        }

        File[] files = dir.listFiles();

        if (files != null) {

            for (File f : files) {

                if (f.isDirectory() || f.getName().toLowerCase().endsWith(".txt")) {
                    model.addElement(f);
                }
            }
        }
    }

    private class FileRenderer extends DefaultListCellRenderer {

        FileSystemView view = FileSystemView.getFileSystemView();

        public Component getListCellRendererComponent(
                JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            File file = (File) value;

            setText(file.getName().isEmpty() ? file.getPath() : file.getName());
            setIcon(view.getSystemIcon(file));

            return this;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FileBrowser::new);
    }
}