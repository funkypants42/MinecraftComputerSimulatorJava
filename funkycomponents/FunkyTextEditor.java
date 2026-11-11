package funkycomponents;


import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FontMetrics;

import javax.swing.AbstractListModel;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.text.DefaultHighlighter;
import javax.swing.text.Highlighter;
import javax.swing.text.BadLocationException;

import config.UIConstants;

public class FunkyTextEditor extends JScrollPane {

  private JTextArea fileTextArea;
  private JList<String> rowList;
  private int runningLine = -1;
  private Object runningLineHighlight;

  public FunkyTextEditor() {

    // ===== Text Area =====
      fileTextArea = new JTextArea();
      fileTextArea.setFont(UIConstants.PLAIN_12);
      
      fileTextArea.setBackground(UIConstants.LIGHTER_MAIN_BLUE);
      fileTextArea.setForeground(Color.WHITE);
      fileTextArea.setCaretColor(Color.WHITE);
      fileTextArea.setBounds(ABORT, HORIZONTAL_SCROLLBAR_ALWAYS, WIDTH, 2);

    // ===== Row numbers using dynamic AbstractListModel =====
      rowList = new JList<>(new AbstractListModel<String>() {
        @Override
        public int getSize() {
          return Math.max(1, fileTextArea.getLineCount());
        }

        @Override
        public String getElementAt(int index) {
          return String.valueOf(index + 1);
        }
      });

      rowList.setFont(UIConstants.PLAIN_12);
      rowList.setOpaque(true);
      rowList.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      rowList.setForeground(Color.WHITE);
      rowList.setFocusable(false);


    // make each JList cell exactly the line height of the text area
    FontMetrics fm = fileTextArea.getFontMetrics(UIConstants.PLAIN_12);
    rowList.setFixedCellHeight(fm.getHeight());

    // right-align numbers
    rowList.setCellRenderer(new DefaultListCellRenderer() {
      @Override
      public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, false, false);

        label.setHorizontalAlignment(SwingConstants.RIGHT);

        // ADD SPACE AFTER THE NUMBER
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 6));
        label.setOpaque(true);
        if (index + 1 == runningLine) {
          label.setBackground(UIConstants.HIGHLIGHT_BUTTON_BLUE);
          label.setForeground(Color.YELLOW);
        } else {
          label.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
          label.setForeground(Color.WHITE);
        }

        return label;
      }
    });

    // ===== Scroll Pane =====
      super.setViewportView(fileTextArea);
      this.setRowHeaderView(rowList);
      this.setBorder(UIConstants.MAIN_BORDER);
      
      JPanel corner = new JPanel();
      JPanel corner2 = new JPanel();
      corner.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      corner2.setBackground(UIConstants.DARKER_LIGHTER_MAIN_BLUE);
      this.setCorner(JScrollPane.LOWER_RIGHT_CORNER, corner);
      this.setCorner(JScrollPane.LOWER_LEFT_CORNER, corner2);

      this.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
      
        @Override
        protected void configureScrollBarColors() {
          thumbColor = new Color(80, 80, 160);
          trackColor = UIConstants.DARKER_LIGHTER_MAIN_BLUE;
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
          thumbColor = new Color(80, 80, 160);
          trackColor = UIConstants.DARKER_LIGHTER_MAIN_BLUE;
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

  

    // ===== Document Listener to repaint rowList and update width =====
    fileTextArea.getDocument().addDocumentListener(new DocumentListener() {
      private void update() {
        rowList.revalidate();
        rowList.repaint();
        updateRowListWidth();
      }
      @Override public void insertUpdate(DocumentEvent e) { update(); }
      @Override public void removeUpdate(DocumentEvent e) { update(); }
      @Override public void changedUpdate(DocumentEvent e) { update(); }
    });

    // ===== Adjust cell height & width if font/line height changes =====
    fileTextArea.addComponentListener(new java.awt.event.ComponentAdapter() {
      public void componentResized(java.awt.event.ComponentEvent e) {
        FontMetrics fm2 = fileTextArea.getFontMetrics(fileTextArea.getFont());
        rowList.setFixedCellHeight(fm2.getHeight());
        updateRowListWidth();
      }
    });

    // Initial width setup
    updateRowListWidth();
  }

  // === Seters ===
  public void setText(String text) {
    fileTextArea.setText(text);
    setRunningLine(-1);
  }

  public void setRunningLine(int line) {
    Highlighter highlighter = fileTextArea.getHighlighter();
    if (runningLineHighlight != null) {
      highlighter.removeHighlight(runningLineHighlight);
      runningLineHighlight = null;
    }

    if (line < 1 || line > fileTextArea.getLineCount()) {
      runningLine = -1;
      rowList.repaint();
      return;
    }

    runningLine = line;
    rowList.repaint();
    try {
      int lineStart = fileTextArea.getLineStartOffset(line - 1);
      int lineEnd = fileTextArea.getLineEndOffset(line - 1);
      runningLineHighlight = highlighter.addHighlight(
          lineStart,
          lineEnd,
          new DefaultHighlighter.DefaultHighlightPainter(UIConstants.HIGHLIGHT_BUTTON_BLUE));
    } catch (BadLocationException e) {
      throw new IllegalStateException("Could not highlight editor line " + line, e);
    }
  }

  
  // === Geters ===
  public String getText() {
    return fileTextArea.getText();
  }

  // Dynamically calculate width based on number of digits
  private void updateRowListWidth() {
    int lines = Math.max(1, fileTextArea.getLineCount());
    FontMetrics fm = rowList.getFontMetrics(rowList.getFont());
    int digits = String.valueOf(lines).length();
    int width = fm.charWidth('0') * digits + 12; // padding
    rowList.setFixedCellWidth(width);
    rowList.revalidate();
  }
}
