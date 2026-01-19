import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

public class FunkyDropBox<E> extends JComboBox<E> {

    public FunkyDropBox (E[] options ) {

        super(options);

        this.setOpaque(false);
        this.setBackground(ComputerMain.BUTTON_BLUE);
        this.setForeground(Color.WHITE);
        this.setBorder(ComputerMain.BUTTON_BORDER);
        this.setFocusable(false);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton("▼");
                arrow.setFont(new Font("Monocraft", Font.PLAIN, 15));
                arrow.setBorder(null);
                arrow.setFocusPainted(false);
                arrow.setContentAreaFilled(false);
                arrow.setOpaque(false);
                arrow.setForeground(Color.WHITE);
                arrow.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                return arrow;
            }
            @Override
            protected ComboPopup createPopup() {
                BasicComboPopup popup = (BasicComboPopup) super.createPopup();
                popup.getList().setBackground(ComputerMain.BUTTON_BLUE);
                popup.getList().setForeground(Color.WHITE);
                popup.setBorder(ComputerMain.BUTTON_BORDER);
                return popup;
            }
        });
    }   
}
