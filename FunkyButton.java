import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.JButton;


public class FunkyButton extends JButton{

    public FunkyButton(String name) {

        super(name);
        this.setForeground(Color.WHITE);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.setFocusPainted(false);
        this.setContentAreaFilled(false);
        this.setBorder(ComputerMain.BUTTON_BORDER);
        this.setOpaque(true);
        this.setBackground(ComputerMain.BUTTON_BLUE);
        this.setFont(new Font("Monocraft", Font.PLAIN, 12));
        

        // Hover effect
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                FunkyButton.this.setBackground(ComputerMain.HIGHLIGHT_BUTTON_BLUE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                FunkyButton.this.setBackground(ComputerMain.BUTTON_BLUE);
            }
        });
    }

    public void setFontSize(int fontSize) {

        setFont(new Font("Monocraft", Font.PLAIN, fontSize));
    }
}
