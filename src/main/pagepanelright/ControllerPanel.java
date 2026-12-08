package main.pagepanelright;

import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import config.UIConstants;
import funkycomponents.FunkyButton;
import main.pagepanelleft.InfoModulPanel;
import util.LayoutUtil;

public class ControllerPanel extends JPanel implements MouseListener{

    private ArrayList<JButton> bListControlls = new ArrayList<>();
    
    private static final int CONTROLLER_PANEL_WIDTH = UIConstants.PAGE_PANEL_WIDTH;
    private static final int BUTTON_HEIGHT = 40;
    private static final int BUTTON_PADDING = 10;

    private static byte C1 = 0b0;
    private static byte C2 = 0b0; 
    private static byte C3 = 0b0; 
    private final InfoModulPanel infoModulPanel;
    
    public ControllerPanel(InfoModulPanel infoModulPanel) {
        this.infoModulPanel = infoModulPanel;

        this.setLayout(null);
        this.setBorder(UIConstants.MAIN_BORDER);
        this.setBackground(UIConstants.PRIMARY_COLOR_LIGHTER);

    // ==== Buttosn
        bListControlls.add(new FunkyButton("W"));
        bListControlls.add(new FunkyButton("A"));
        bListControlls.add(new FunkyButton("S"));
        bListControlls.add(new FunkyButton("D"));
        bListControlls.add(new FunkyButton("J"));
        bListControlls.add(new FunkyButton("K"));

        LayoutUtil.layoutRow(this,bListControlls,0,0,BUTTON_HEIGHT,CONTROLLER_PANEL_WIDTH,BUTTON_PADDING);

        for (JButton b : bListControlls) {
            b.addMouseListener(this);
            this.add(b);
        }

        bindKey("W");
        bindKey("A");
        bindKey("S");
        bindKey("D");
        bindKey("J");
        bindKey("K");
    }

    private void bindKey(String key) {

        // key press
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key + "_pressed");

        getActionMap().put(key + "_pressed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controllerPressed(key);
            }
        });

        // key release
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("released " + key), key + "_released");

        getActionMap().put(key + "_released", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controllerReleased(key);
            }
        });
    }

    private void controllerPressed(String key) {
        switch (key) {
            case "W": C1 |= 0b10000000; break;
            case "A": C1 |= 0b01000000; break;
            case "S": C1 |= 0b00100000; break;
            case "D": C1 |= 0b00010000; break;
            case "J": C1 |= 0b00001000; break;
            case "K": C1 |= 0b00000100; break;
            default: break;
        }
        infoModulPanel.update();
    }

    private void controllerReleased(String key) {
        switch (key) {
            case "W": C1 &= ~(0b10000000); break;
            case "A": C1 &= ~(0b01000000); break;
            case "S": C1 &= ~(0b00100000); break;
            case "D": C1 &= ~(0b00010000); break;
            case "J": C1 &= ~(0b00001000); break;
            case "K": C1 &= ~(0b00000100); break;
            default: break;
        }
        infoModulPanel.update();
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("click clack");
        String key = ((JButton) e.getSource()).getText();
        if (!key.equals("W")) {
            controllerPressed(key);
            controllerReleased(key);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("pres me ;)");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("REales me");
    }

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}


    public static int getC1() {
        return C1 & 0xFF;
    }
    public static int getC2() {
        return C2 & 0xFF;
    }
    public static int getC3() {
        return C3 & 0xFF;
    }
}
