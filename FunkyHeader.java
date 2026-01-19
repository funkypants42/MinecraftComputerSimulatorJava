import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FunkyHeader extends JPanel {

    private Point mouseDown;

    private static final int TITLE_BAR_HEIGHT = 30;
    private static final int LABEL_HEIGHT = 15;

    private boolean isClicking = false;

    public FunkyHeader(Window parent, int width, String titleText) {

        setLayout(null);
        setBounds(0, 0, width, TITLE_BAR_HEIGHT);
        setBackground(ComputerMain.HEADER_BLUE);
        setBorder(ComputerMain.MAIN_BORDER);


        // ===== Title =====
        JLabel title = new JLabel(titleText);
            title.setBounds(10, (TITLE_BAR_HEIGHT - LABEL_HEIGHT) / 2, width - 50, LABEL_HEIGHT);
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Monocraft", Font.BOLD, 12));

        // ===== Close Button =====
        JLabel closeB = new JLabel("X", SwingConstants.CENTER);
            closeB.setBounds(width - TITLE_BAR_HEIGHT, 0, TITLE_BAR_HEIGHT, TITLE_BAR_HEIGHT);
            closeB.setFont(new Font("Monocraft", Font.BOLD, 14));
            closeB.setForeground(Color.WHITE);
            closeB.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            closeB.setOpaque(false);

            closeB.addMouseListener(new MouseAdapter() {
                
                @Override
                public void mouseClicked(MouseEvent e) {
                    parent.dispose();
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    closeB.setOpaque(true);
                    closeB.setBackground(new Color(180, 50, 50));
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    closeB.setOpaque(false);
                    isClicking = false;
                    repaint();
                }
                @Override
                public void mousePressed(MouseEvent e) {
                    isClicking = true;
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    if (isClicking) parent.dispose();
                }
            });

        this.add(closeB);
        this.add(title);

        // ===== Window Dragging =====
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                mouseDown = e.getPoint();
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            public void mouseDragged(MouseEvent e) {
                Point p = e.getLocationOnScreen();
                parent.setLocation(p.x - mouseDown.x, p.y - mouseDown.y);
            }
        });
    }
}
