import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class PixelDisplay extends JPanel {

    private static final int BORDER = ComputerMain.MAIN_BORDER_THICKNESS;
    private static final int PIXELS = 128;
    private static final int PIXEL_SIZE = 4;

    private static final int GRID_SIZE = PIXELS * PIXEL_SIZE;
    private static final int TOTAL_SIZE = GRID_SIZE + BORDER * 2;

    public PixelDisplay() {
        this.setBorder(ComputerMain.MAIN_BORDER);
    }
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(TOTAL_SIZE, TOTAL_SIZE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Optional: background
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Grid
        g2.setColor(Color.DARK_GRAY);
        for (int i = 0; i <= PIXELS; i++) {
            int p = BORDER + i * PIXEL_SIZE;

            // horizontal
            g2.drawLine(BORDER, p, BORDER + GRID_SIZE, p);
            // vertical
            g2.drawLine(p, BORDER, p, BORDER + GRID_SIZE);
        }

        // Pixels
        g2.setColor(Color.WHITE);
        for (int y = 0; y < PIXELS; y++) {
            for (int x = 0; x < PIXELS; x++) {
                if (ComputerMain.pixelDisplay[y][x]) {
                    g2.fillRect(
                        BORDER + x * PIXEL_SIZE,
                        BORDER + (PIXELS - y - 1) * PIXEL_SIZE,
                        PIXEL_SIZE,
                        PIXEL_SIZE
                    );
                }
            }
        }
    }
}
