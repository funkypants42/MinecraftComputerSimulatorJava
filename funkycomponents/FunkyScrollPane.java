package funkycomponents;


import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicScrollBarUI;

import config.UIConstants;

public class FunkyScrollPane extends JScrollPane {

  private JComponent fileTextArea;

  public FunkyScrollPane(JComponent textArea) {

    // ===== Text Area =====
      fileTextArea = textArea;
      fileTextArea.setBounds(ABORT, HORIZONTAL_SCROLLBAR_ALWAYS, WIDTH, 2);

    // ===== Scroll Pane =====
      super.setViewportView(fileTextArea);
      this.setBorder(UIConstants.MAIN_BORDER);
      
      JPanel corner = new JPanel();
      JPanel corner2 = new JPanel();
      corner.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
      corner2.setBackground(UIConstants.DARKER_LIGHTER_MAIN_COLOR);
      this.setCorner(JScrollPane.LOWER_RIGHT_CORNER, corner);
      this.setCorner(JScrollPane.LOWER_LEFT_CORNER, corner2);

      this.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
      
        @Override
        protected void configureScrollBarColors() {
          thumbColor = UIConstants.LIGHTER_LIGHTER_MAIN_COLOR;
          trackColor = UIConstants.DARKER_LIGHTER_MAIN_COLOR;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
          return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
          return createZeroButton();
        }

        private JButton createZeroButton() {
          JButton button = new JButton();
          button.setPreferredSize(new Dimension(0, 0));
          button.setMinimumSize(new Dimension(0, 0));
          button.setMaximumSize(new Dimension(0, 0));
          return button;
        }
      });
      this.getHorizontalScrollBar().setUI(new BasicScrollBarUI() {

        @Override
        protected void configureScrollBarColors() {
          thumbColor = UIConstants.LIGHTER_LIGHTER_MAIN_COLOR;
          trackColor = UIConstants.DARKER_LIGHTER_MAIN_COLOR;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
          return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
          return createZeroButton();
        }

        private JButton createZeroButton() {
          JButton button = new JButton();
          button.setPreferredSize(new Dimension(0, 0));
          button.setMinimumSize(new Dimension(0, 0));
          button.setMaximumSize(new Dimension(0, 0));
          return button;
        }
      });
  }

  /*public String getText() {
    return fileTextArea.getText();
  }*/
}