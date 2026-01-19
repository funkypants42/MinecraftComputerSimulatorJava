import javax.swing.*;


public class WindowFrame extends JFrame {

    // fixed spelling and kept same intent
    private static final int HEADER_HEIGHT = 30;

    // keep this if you need to reference a border thickness for child components,
    // but do NOT add it into the window width/height calculation below
    public static final int BORDER_THICKNESS = 3; // used by components, not added again to window

    // Pixel area: grid size (128 * 4) + 1 for the final grid line
    public static final int PIXEL_DISPLAY_SIZE = 128 * 4 + 1 + BORDER_THICKNESS * 2; // 513

    // text area height (content height only)
    public static final int TEXT_DISPLAY_HEIGHT = 20;

    private static final int OFFSET_EDGE = 10;
    private static final int OFFSET_SPACE = 15;

    private static final int BUTTON_PANEL_HEIGHT = 60;

    // window content area dimensions (do NOT add border thickness again)
    private static final int WINDOW_WIDTH =
        OFFSET_EDGE * 2 + OFFSET_SPACE + 2 * PIXEL_DISPLAY_SIZE;

    private static final int WINDOW_HEIGHT =
        OFFSET_EDGE * 2
        + PIXEL_DISPLAY_SIZE
        + TEXT_DISPLAY_HEIGHT
        + HEADER_HEIGHT
        + BUTTON_PANEL_HEIGHT
        + OFFSET_SPACE;    

    public WindowFrame() {
        this.setUndecorated(true);
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.getContentPane().setBackground(ComputerMain.MAIN_BLUE);
        this.setLocationRelativeTo(null);
        ((JComponent) getContentPane()).setBorder(ComputerMain.MAIN_BORDER);

        PixelDisplay pixelD = new PixelDisplay();
          pixelD.setBounds(OFFSET_EDGE, TEXT_DISPLAY_HEIGHT + OFFSET_EDGE + HEADER_HEIGHT, PIXEL_DISPLAY_SIZE, PIXEL_DISPLAY_SIZE);

        TextDisplay textD = new TextDisplay();
          textD.setBounds(OFFSET_EDGE, OFFSET_EDGE + HEADER_HEIGHT, PIXEL_DISPLAY_SIZE, TEXT_DISPLAY_HEIGHT + OFFSET_EDGE);

        FilePanel fileP = new FilePanel();
          fileP.setBounds(PIXEL_DISPLAY_SIZE + OFFSET_SPACE + OFFSET_EDGE, OFFSET_EDGE + HEADER_HEIGHT, PIXEL_DISPLAY_SIZE, PIXEL_DISPLAY_SIZE + TEXT_DISPLAY_HEIGHT);
          fileP.setBackground(ComputerMain.LIGHTER_MAIN_BLUE);

        ButtonPanel buttonP = new ButtonPanel();
          buttonP.setBounds(OFFSET_EDGE, OFFSET_EDGE + OFFSET_SPACE + PIXEL_DISPLAY_SIZE + TEXT_DISPLAY_HEIGHT + HEADER_HEIGHT, PIXEL_DISPLAY_SIZE * 2 + OFFSET_SPACE, BUTTON_PANEL_HEIGHT);

        FunkyHeader titleBar = new FunkyHeader(this, WINDOW_WIDTH, "Funky's Minecraft Computer Simulator");

        this.add(pixelD);
        this.add(textD);
        this.add(fileP);
        this.add(buttonP);
        this.add(titleBar);
        
        this.setVisible(true);
    }
}