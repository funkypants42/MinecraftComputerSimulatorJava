import java.awt.*;
import javax.swing.*;

public class FileSaveDialog extends JDialog {

    private static final String[] FILE_TYPES = {
        " Schematic",
        " Text File (MineFunk)",
        " Text file (Machine Code)"
    };

    private static final int PADDING_WIDTH = 10;
    private static final int PADDING_HEIGHT = 40;
    private static final int TEXT_WIDTH = 165;
    private static final int BOX_WIDTH = 250;
    private static final int BUTTON_WIDTH = 100;
    private static final int BUTTON_HEIGHT = 30;
    
    private static final int SAVE_WINDOW_HEIGHT = 120;
    private static final int SAVE_WINDOW_WIDTH = PADDING_WIDTH * 3 + TEXT_WIDTH + BOX_WIDTH;

    public FileSaveDialog (JFrame parent) {
        
        super(parent, "Save File", true);
        this.setUndecorated(true);
        this.setSize(SAVE_WINDOW_WIDTH, SAVE_WINDOW_HEIGHT);
        this.setLayout(null);
        this.getContentPane().setBackground(ComputerMain.MAIN_BLUE);
        this.setLocationRelativeTo(parent);
        ((JComponent) getContentPane()).setBorder(ComputerMain.MAIN_BORDER);

        Font font = new Font("Monocraft", Font.PLAIN, 12);

        // ===== Custom Header =====
        FunkyHeader titleBar = new FunkyHeader(this, SAVE_WINDOW_WIDTH, "Save file");
        
        // ===== Label With Some Text =====
        JLabel text = new JLabel("Save this file as a:");
            text.setBounds(PADDING_WIDTH, PADDING_HEIGHT, TEXT_WIDTH, 15);
            text.setFont(font);
            text.setForeground(Color.WHITE);

        // ===== ComboBox With Diffrent File Types  =====
        FunkyDropBox<String> fileChooser = new FunkyDropBox<>(FILE_TYPES);
            fileChooser.setBounds(TEXT_WIDTH + PADDING_WIDTH, PADDING_HEIGHT - 5, BOX_WIDTH, 25);
            fileChooser.setFont(font);

          
        // ===== Save Button =====
        FunkyButton button = new FunkyButton("Save");
            button.setBounds(40, 75, BUTTON_WIDTH, BUTTON_HEIGHT);

             // Action
            button.addActionListener(e -> {
                JFileChooser f = new JFileChooser();
                f.showSaveDialog(this);
            });

        add(text);
        add(button);
        add(fileChooser);
        add(titleBar);
    }
}
