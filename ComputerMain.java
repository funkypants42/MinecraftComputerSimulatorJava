import java.awt.Color;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.border.MatteBorder;


public class ComputerMain {


    // ===== Important Values =====
      public static String textDisplay = "";
    
      public static boolean[][] pixelDisplay = new boolean[128][128];

      public static String textInTextArea = "";

      public static ArrayList<Integer> highLigter = new ArrayList<>();



    // ===== Colors And Borders =====
      public static final Color MAIN_BLUE = new Color(36, 29, 99);
      public static final Color LIGHTER_MAIN_BLUE = new Color(46, 39, 109);
      public static final Color DARKER_LIGHTER_MAIN_BLUE = new Color(40, 33, 103);
    
      public static final Color HEADER_BLUE = new Color(28, 22, 80);
    
      public static final Color BUTTON_BLUE = new Color(50, 50, 110);
      public static final Color HIGHLIGHT_BUTTON_BLUE = new Color(70, 70, 130);

      public static final Color BORDER_BLUE = new Color(18, 12, 70);
      public static final int MAIN_BORDER_THICKNESS = 3;
      public static final MatteBorder MAIN_BORDER = BorderFactory.createMatteBorder(MAIN_BORDER_THICKNESS,MAIN_BORDER_THICKNESS,MAIN_BORDER_THICKNESS,MAIN_BORDER_THICKNESS, ComputerMain.BORDER_BLUE);
      public static final MatteBorder BUTTON_BORDER = BorderFactory.createMatteBorder(2, 2, 2, 2, ComputerMain.BORDER_BLUE);



    public static void main(String[] args) {

        // Sets all values in the pixel display as false
        for (int i = 0; i < 128; i++) {
            for (int j = 0; j < 128; j++) {
                pixelDisplay[i][j] = false;
            }
        }

        // Calls for the windowframe
        new WindowFrame();      
    }  
}
