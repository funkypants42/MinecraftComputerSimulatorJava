import javax.swing.*;
import java.awt.*;


public class TextDisplay extends JPanel{

    public TextDisplay() { 
        this.setForeground(Color.WHITE);
        this.setBackground(Color.BLACK);
        this.setBorder(ComputerMain.MAIN_BORDER);
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setFont(new Font("Monocraft", Font.PLAIN, 12));
        g.drawString(ComputerMain.textDisplay, 1 + ComputerMain.MAIN_BORDER_THICKNESS, WindowFrame.TEXT_DISPLAY_HEIGHT - 5);
    }
}