package funkycomponents;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JTextArea;

import config.UIConstants;

public class FunkyError extends JDialog implements ActionListener {

  private static final int ERROR_WINDOW_HEIGHT = 220;
  private static final int ERROR_WINDOW_WIDTH = 500;

  private static final int BOX_PADDING = 12;

  private static final int ERROR_DESCRIPTION_HEIGHT = 100;

  public FunkyError(String messege) {

    this.setUndecorated(true);
    this.setModal(true);
    this.setLayout(null);
    this.getContentPane().setBackground(UIConstants.MAIN_BLUE);
    ((JComponent) this.getContentPane()).setBorder(UIConstants.BUTTON_BORDER);
    this.setSize(ERROR_WINDOW_WIDTH,ERROR_WINDOW_HEIGHT);
    this.setLocationRelativeTo(null);
    
    // ===== Error Description =====
      JTextArea errorDescription = new JTextArea();
      errorDescription.setText(messege);
      errorDescription.setBounds(
        BOX_PADDING,
        40,
        ERROR_WINDOW_WIDTH - 2*BOX_PADDING,
        ERROR_DESCRIPTION_HEIGHT
      );
      errorDescription.setForeground(Color.WHITE);
      errorDescription.setFont(UIConstants.PLAIN_10);
      errorDescription.setBackground(UIConstants.MAIN_BLUE);
      errorDescription.setFocusable(false);
      errorDescription.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
      errorDescription.setCaretColor(Color.WHITE);
      errorDescription.setCaretPosition(0);

     // ===== Scroll area =====
      FunkyScrollPane scroll_area = new FunkyScrollPane(errorDescription);
      scroll_area.setBounds(
        BOX_PADDING,
        40,
        ERROR_WINDOW_WIDTH - 2*BOX_PADDING,
        ERROR_DESCRIPTION_HEIGHT
      );
      scroll_area.setBorder(UIConstants.MAIN_BORDER);
      this.add(scroll_area);
    
    // ===== Close Button =====
      FunkyButton closeButton = new FunkyButton("Close");
      closeButton.setFont(UIConstants.PLAIN_12);
      closeButton.setBounds(12,ERROR_WINDOW_HEIGHT - 30 - 5,closeButton.getText().length() * 11,30);
      closeButton.addActionListener(this);
      this.add(closeButton);

    // ===== Header =====
      this.add(new FunkyHeader(this,ERROR_WINDOW_WIDTH,"Error"));
    
    this.setVisible(true);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    this.dispose();
  }
}
