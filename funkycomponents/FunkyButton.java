package funkycomponents;

import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JButton;

import config.UIConstants;

public class FunkyButton extends JButton{

    public FunkyButton(String name) {

        super(name);
        this.setForeground(Color.WHITE);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.setFocusPainted(false);
        this.setContentAreaFilled(false);
        this.setBorder(UIConstants.BUTTON_BORDER);
        this.setOpaque(true);
        this.setBackground(UIConstants.BUTTON_BLUE);
        this.setFont(UIConstants.PLAIN_12);
        

        // Hover effect
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                FunkyButton.this.setBackground(UIConstants.HIGHLIGHT_BUTTON_BLUE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                FunkyButton.this.setBackground(UIConstants.BUTTON_BLUE);
            }
        });
    }
}
