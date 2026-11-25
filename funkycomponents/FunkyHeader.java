package funkycomponents;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import config.UIConstants;

public class FunkyHeader extends JPanel {

  private static final int LABEL_HEIGHT = UIConstants.HEADER_HEIGHT / 2;

  private Point mouseDown;
  private boolean isClicking = false;

  public FunkyHeader(Window parent, int width, String titleText) {

    this.setLayout(null);
    this.setBounds(0, 0, width, UIConstants.HEADER_HEIGHT);
    this.setBackground(UIConstants.HEADER_COLOR);
    this.setBorder(UIConstants.MAIN_BORDER);

    // ===== Title =====
    JLabel title = new JLabel(titleText);
      title.setBounds(10, (UIConstants.HEADER_HEIGHT - LABEL_HEIGHT) / 2, width - 50, LABEL_HEIGHT);
      title.setForeground(Color.WHITE);
      title.setFont(UIConstants.BOLD_12);

    // ===== Close Button =====
    JLabel closeB = new JLabel("X", SwingConstants.CENTER);
      closeB.setBounds(width - UIConstants.HEADER_HEIGHT + 3, 3, UIConstants.HEADER_HEIGHT - 6, UIConstants.HEADER_HEIGHT - 6);
      closeB.setFont(UIConstants.BOLD_14);
      closeB.setForeground(Color.WHITE);
      closeB.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      closeB.setOpaque(false);
      closeB.addMouseListener(new MouseAdapter() {
          
        @Override
        public void mouseClicked(MouseEvent e) {
          parent.dispatchEvent(new WindowEvent(parent, WindowEvent.WINDOW_CLOSING));
        }

        @Override
        public void mouseEntered(MouseEvent e) {
          closeB.setOpaque(true);
          closeB.setBackground(UIConstants.HEADER_CLOSE_COLOR);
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
          if (isClicking) parent.dispatchEvent(new WindowEvent(parent, WindowEvent.WINDOW_CLOSING));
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
