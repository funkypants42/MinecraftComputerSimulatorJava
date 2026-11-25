package config;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.border.MatteBorder;

public final class UIConstants {

    // --- Main Colors ---
      public static final Color MAIN_COLOR = new Color(36, 29, 99);
      public static final Color LIGHTER_MAIN_COLOR = new Color(46, 39, 109);
      public static final Color LIGHTER_LIGHTER_MAIN_COLOR = new Color(80, 80, 160);
      public static final Color DARKER_LIGHTER_MAIN_COLOR = new Color(40, 33, 103);
    
    // --- Button Colors ---
      public static final Color BUTTON_COLOR = new Color(50, 50, 110);
      public static final Color BUTTON_HIGHLIGHT_COLOR = new Color(70, 70, 130);

    // --- Header ---
      public static final int HEADER_HEIGHT = 30;
      public static final Color HEADER_COLOR = new Color(28, 22, 80);
      public static final Color HEADER_CLOSE_COLOR = new Color(180, 50, 50);

    // --- List Colors ---
      public static final Color LIST_HIGHLIGHT_COLOR = new Color(0, 120, 215);

    // --- Borders ---
      public static final Color BORDER_COLOR = new Color(18, 12, 70);
      public static final int BORDER_THICKNESS_LARGER = 5;
      public static final MatteBorder LARGER_BORDER = BorderFactory.createMatteBorder(BORDER_THICKNESS_LARGER,BORDER_THICKNESS_LARGER,BORDER_THICKNESS_LARGER,BORDER_THICKNESS_LARGER,BORDER_COLOR);
      public static final int BORDER_THICKNESS_MAIN = 3;
      public static final MatteBorder MAIN_BORDER = BorderFactory.createMatteBorder(BORDER_THICKNESS_MAIN,BORDER_THICKNESS_MAIN,BORDER_THICKNESS_MAIN,BORDER_THICKNESS_MAIN,BORDER_COLOR);
      public static final int BORDER_THICKNESS_BUTTON = 2; 
      public static final MatteBorder BUTTON_BORDER = BorderFactory.createMatteBorder(BORDER_THICKNESS_BUTTON,BORDER_THICKNESS_BUTTON,BORDER_THICKNESS_BUTTON,BORDER_THICKNESS_BUTTON,BORDER_COLOR);
      public static final int BORDER_THICKNESS_NO = 0;
      public static final MatteBorder NO_BORDER = BorderFactory.createMatteBorder(BORDER_THICKNESS_NO,BORDER_THICKNESS_NO,BORDER_THICKNESS_NO,BORDER_THICKNESS_NO,BORDER_COLOR);

    // --- Fonts ---
      public static final String FONT = "Monocraft";
      public static final Font PLAIN_7  = new Font(FONT, Font.PLAIN,7);
      public static final Font PLAIN_8  = new Font(FONT, Font.PLAIN,8);
      public static final Font PLAIN_9  = new Font(FONT, Font.PLAIN,9);
      public static final Font PLAIN_10 = new Font(FONT, Font.PLAIN,10);
      public static final Font PLAIN_11 = new Font(FONT, Font.PLAIN,11);
      public static final Font PLAIN_12 = new Font(FONT, Font.PLAIN,12);
      public static final Font PLAIN_13 = new Font(FONT, Font.PLAIN,13);
      public static final Font PLAIN_14 = new Font(FONT, Font.PLAIN,14);
      public static final Font PLAIN_15 = new Font(FONT, Font.PLAIN,15);
      public static final Font BOLD_12  = new Font(FONT, Font.BOLD,12);
      public static final Font BOLD_13  = new Font(FONT, Font.BOLD,13);
      public static final Font BOLD_14  = new Font(FONT, Font.BOLD,14);

    // --- Offsets ---
      public static final int OFFSET_EDGE = 10;
      public static final int OFFSET_SPACE = 15;

    // --- Screen ---
      public static final int PIXELS = 128;
      public static final int PIXEL_SIZE = 4;
      public static final int TEXT_DISPLAY_HEIGHT = 20;
      public static final int PIXEL_DISPLAY_SIZE =  PIXELS * PIXEL_SIZE + 1 + BORDER_THICKNESS_MAIN * 2;

    // --- Menu panel ---
      public static final int MENU_PANEL_HEIGHT = 30;

    // --- Page Panel ---
      public static final int PAGE_PANEL_WIDTH = PIXEL_DISPLAY_SIZE;
      public static final int PAGE_PANEL_HEIGHT = PAGE_PANEL_WIDTH + TEXT_DISPLAY_HEIGHT + MENU_PANEL_HEIGHT;

    // --- Button Panel ---
      public static final int BUTTON_PANEL_HEIGHT = 60;
      public static final int BUTTON_PANEL_WIDTH = PAGE_PANEL_WIDTH * 2 + OFFSET_SPACE;

    // --- Window ---
      public static final int WINDOW_WIDTH = OFFSET_EDGE * 2 + OFFSET_SPACE + 2 * PAGE_PANEL_WIDTH;
      public static final int WINDOW_HEIGHT = OFFSET_EDGE * 2 + PAGE_PANEL_HEIGHT + HEADER_HEIGHT + BUTTON_PANEL_HEIGHT + OFFSET_SPACE;
    
}
