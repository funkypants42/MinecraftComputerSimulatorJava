package util;

import java.util.ArrayList;
import javax.swing.JComponent;

public final class ButtonLayoutUtil {

  public static void layoutRow(JComponent parent, ArrayList<? extends JComponent> buttons, int y, int x, int buttonHeight, int Totalwidth, int padding ) {

    int n = buttons.size();

    int buttonWidth = (Totalwidth - padding * (n + 1)) / n;

    for (int i = 0; i < n; i++) buttons.get(i).setBounds(padding + i * (buttonWidth + padding) + x, y, buttonWidth, buttonHeight);
  }
}
