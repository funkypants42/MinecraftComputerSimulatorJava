import java.util.ArrayList;

import javax.swing.*;

public class ButtonPanel extends JPanel {

    private static ArrayList<JButton> bListRunning = new ArrayList<>();
    
    
    public ButtonPanel() {

                this.setBorder(ComputerMain.BUTTON_BORDER);

        this.setBackground(ComputerMain.BUTTON_BLUE);

        bListRunning.add(new FunkyButton("Run"));
        bListRunning.add(new FunkyButton("Halt"));
        bListRunning.add(new FunkyButton("Reset"));

        JSlider slider = new JSlider();

        this.add(slider);

        this.add(bListRunning.get(0));
        this.add(bListRunning.get(1));
        this.add(bListRunning.get(2));

    }
}
