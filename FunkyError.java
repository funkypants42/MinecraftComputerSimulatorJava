import java.awt.Color;

import javax.swing.*;

public class FunkyError extends JDialog {

    private static final int ERROR_WINDOW_HEIGHT = 45;
    private static final int ERROR_WINDOW_WIDTH = 900;

    public FunkyError(String typeOferror, String messege) {

     
        this.setUndecorated(true);
        this.setModal(true);
        this.setLayout(null);
        this.getContentPane().setBackground(ComputerMain.MAIN_BLUE);
        ((JComponent) getContentPane()).setBorder(ComputerMain.MAIN_BORDER);
        this.setSize(400,400);
        this.setLocationRelativeTo(null);
        
        JLabel errorLabel = new JLabel("A " + typeOferror + "was thrown (" + messege + ")");

        errorLabel.setBounds(8,8,ERROR_WINDOW_WIDTH,ERROR_WINDOW_HEIGHT);
        errorLabel.setForeground(Color.WHITE);
        
        add(new FunkyHeader(this,ERROR_WINDOW_WIDTH,"Error"));
        add(errorLabel);

        this.setVisible(true); // blocks until dialog closes
    } 
}
