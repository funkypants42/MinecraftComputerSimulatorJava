import java.awt.*;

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

public class FunkyTextEditor extends JScrollPane {

    private JTextArea fileTextArea;
    private JList<String> rowList;

    public FunkyTextEditor() {

        Font fontSize12 = new Font("Monocraft", Font.PLAIN, 12);

        // ===== Text Area =====
            fileTextArea = new JTextArea();
            fileTextArea.setFont(fontSize12);
            
            fileTextArea.setBackground(ComputerMain.LIGHTER_MAIN_BLUE);
            fileTextArea.setForeground(Color.WHITE);
            fileTextArea.setCaretColor(Color.WHITE);
            fileTextArea.setBounds(ABORT, HORIZONTAL_SCROLLBAR_ALWAYS, WIDTH, 2);;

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

            rowList.setFont(fontSize12);
            rowList.setOpaque(true);
            rowList.setBackground(ComputerMain.DARKER_LIGHTER_MAIN_BLUE);
            rowList.setForeground(Color.WHITE);
            rowList.setFocusable(false);

            
            

        // make each JList cell exactly the line height of the text area
        FontMetrics fm = fileTextArea.getFontMetrics(fontSize12);
        int lineHeight = fm.getHeight();
        rowList.setFixedCellHeight(lineHeight);

        // right-align numbers
        rowList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                    JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, false, false);

                    label.setHorizontalAlignment(SwingConstants.RIGHT);

                    // ADD SPACE AFTER THE NUMBER
                    label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 6));

                    return label;
                }
            }
        );

        // ===== Scroll Pane =====
        super.setViewportView(fileTextArea);
            
            this.setRowHeaderView(rowList);
   
            this.setBorder(ComputerMain.MAIN_BORDER);
            
            JPanel corner = new JPanel();
            JPanel corner2 = new JPanel();
            corner.setBackground(ComputerMain.DARKER_LIGHTER_MAIN_BLUE);
            corner2.setBackground(ComputerMain.DARKER_LIGHTER_MAIN_BLUE);
            this.setCorner(JScrollPane.LOWER_RIGHT_CORNER, corner);
            this.setCorner(JScrollPane.LOWER_LEFT_CORNER, corner2);

            this.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            
                @Override
                protected void configureScrollBarColors() {
                    thumbColor = new Color(80, 80, 160);
                    trackColor = ComputerMain.DARKER_LIGHTER_MAIN_BLUE;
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
                    trackColor = ComputerMain.DARKER_LIGHTER_MAIN_BLUE;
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