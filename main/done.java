package main;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JTextArea;

import config.UIConstants;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyHeader;

public class done extends JDialog implements ActionListener {

  private final int DONE_WINDOW_HEIGHT = 150;
  private final int DONE_WINDOW_WIDTH = 500;

  public done(String messege) {
    
    this.setUndecorated(true);
    this.setModal(true);
    this.setLayout(null);
    this.getContentPane().setBackground(UIConstants.PRIMARY_COLOR);
    ((JComponent) this.getContentPane()).setBorder(UIConstants.MAIN_BORDER);
    this.setSize(DONE_WINDOW_WIDTH,DONE_WINDOW_HEIGHT);
    this.setLocationRelativeTo(null);

      // destription that tells that it stoped
    
    // ===== Description =====
      JTextArea description = new JTextArea();
      description.setFont(UIConstants.PLAIN_12);
      description.setBackground(UIConstants.PRIMARY_COLOR);
      description.setFocusable(false);
      description.setCursor((Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR)));
      description.setForeground(Color.WHITE);
      description.setText("The program has now completed\nTime to execute:\n100 ms to complete");
      description.setBounds(12,50,300,50);
      this.add(description);

    // ===== Close Button =====
      FunkyButton closeButton = new FunkyButton("Close");
      closeButton.setFont(UIConstants.PLAIN_12);
      closeButton.setBounds(12,100,closeButton.getText().length() * 11,30);
      closeButton.addActionListener(this);
      this.add(closeButton);

    // ===== Header =====
      this.add(new FunkyHeader(this,DONE_WINDOW_WIDTH,"Done executing"));
    
    this.setVisible(true);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    this.dispose();
  }
}
