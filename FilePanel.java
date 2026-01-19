import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FilePanel extends JPanel implements ActionListener {

    private static final int BUTTON_AREA_HEIGHT = 70;
    private static final int BUTTON_HEIGHT = 40;
    private static final int BUTTON_PANEL_PADDING = 10;
    private static final int BUTTON_PADDING = 10;

    private static final int CODE_AREA_WIDTH = WindowFrame.PIXEL_DISPLAY_SIZE;
    private static final int CODE_AREA_HEIGHT = CODE_AREA_WIDTH +  + WindowFrame.TEXT_DISPLAY_HEIGHT - BUTTON_AREA_HEIGHT;
    
    private static ArrayList<FunkyButton> buttons = new ArrayList<>();

    public FunkyTextEditor scrollPane;

    public FilePanel() {

        this.setLayout(null);
        this.setBorder(ComputerMain.MAIN_BORDER);
        
        // ===== Text Editor Area =====
        scrollPane = new FunkyTextEditor();
        scrollPane.setBounds(0, 0, CODE_AREA_WIDTH, CODE_AREA_HEIGHT);
        this.add(scrollPane);


        // ===== Buttons =====
        buttons.add(new FunkyButton("Import file"));
        buttons.add(new FunkyButton("Save as"));
        buttons.add(new FunkyButton("Test for compiler"));


        final int BUTTON_WIDTH = (CODE_AREA_WIDTH - BUTTON_PANEL_PADDING * 2) / buttons.size() - BUTTON_PADDING;

        for (int i = 0; i < buttons.size(); i++) {
            buttons.get(i).setBounds((BUTTON_WIDTH + BUTTON_PADDING) * i + BUTTON_PANEL_PADDING, CODE_AREA_HEIGHT  + (BUTTON_AREA_HEIGHT - BUTTON_HEIGHT)/ 2, BUTTON_WIDTH, BUTTON_HEIGHT);
            buttons.get(i).addActionListener(this);
            add(buttons.get(i));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == buttons.get(0)) {
            JFileChooser fi = new JFileChooser();
            fi.showSaveDialog(this);
            
        } else if (e.getSource() == buttons.get(1)) {
            FileSaveDialog saveDialog = new FileSaveDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            saveDialog.setVisible(true);
        } else if (e.getSource() == buttons.get(2)) {
            ComputerMain.textInTextArea = this.scrollPane.getText();
            new Compiler();
        }
    }
}
