package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.basic.BasicSliderUI;

import config.UIConstants;
import funkycomponents.FunkyButton;
import funkycomponents.FunkyClock;
import funkycomponents.FunkyError;
import main.cpu.Runner;
import main.cpu.modules.PixelDisplay;
import main.pagepanelleft.InfoModulPanel;
import main.pagepanelleft.InfoPanel;
import main.pagepanelleft.ScreenPanel;
import main.pagepanelright.FilePanel;
import util.LayoutUtil;

public class ButtonPanel extends JPanel implements ActionListener, ChangeListener {

  private final int SLIDER_WIDTH = 300;
  private final int BUTTON_HEIGHT = 40;
  private final int PADDING = 10;

  private final int BUTTON_AREA_WIDTH = UIConstants.BUTTON_PANEL_WIDTH - SLIDER_WIDTH - PADDING * 2;

  private final Runner runner;
  private final InfoPanel infoPanel;
  private final InfoModulPanel infoModulPanel;
  private final ScreenPanel screenPanel;

  private ArrayList<FunkyButton> bListRunning = new ArrayList<>();
  private JSlider slider = new JSlider(1, 100000, 500); // 0.1-10000 Hz, starting at 50 Hz
  private volatile int clockSpeedTenthsHz = 500;
  private volatile int currentInstructionAddress = -1;
  private JLabel sliderLabel;

  private static FunkyClock clock;
  
  public ButtonPanel(
      Runner runner,
      InfoPanel infoPanel,
      InfoModulPanel infoModulPanel,
      ScreenPanel screenPanel) {
    
    this.runner = runner;
    this.infoPanel = infoPanel;
    this.infoModulPanel = infoModulPanel;
    this.screenPanel = screenPanel;

    this.setLayout(null);
    this.setBorder(UIConstants.MAIN_BORDER);
    this.setBackground(UIConstants.LIGHTER_MAIN_BLUE);

    // ===== Buttons =====
      bListRunning.add(new FunkyButton("Run"));
      bListRunning.add(new FunkyButton("Step"));
      bListRunning.add(new FunkyButton("Halt"));
      bListRunning.add(new FunkyButton("Reset"));

      LayoutUtil.layoutRow(this, bListRunning, PADDING, 0, BUTTON_HEIGHT, BUTTON_AREA_WIDTH, PADDING);

      for (FunkyButton b : bListRunning) {
        b.addActionListener(this);
        this.add(b);
      }

    // ===== Slider to control frequency (Hz) =====
      slider.setBounds(BUTTON_AREA_WIDTH, 25, SLIDER_WIDTH, 30);
      slider.setBackground(UIConstants.MAIN_BLUE);
      slider.setForeground(Color.WHITE);
      slider.setFocusable(false);
      slider.addChangeListener(this);
      slider.setUI(new BasicSliderUI(slider) {
        @Override
        public void paintThumb(Graphics g) {
          g.setColor(UIConstants.HIGHLIGHT_BUTTON_BLUE);
          g.fillOval(thumbRect.x, thumbRect.y, thumbRect.width, thumbRect.height);
        }
        @Override
        public void paintTrack(Graphics g) {
          g.setColor(UIConstants.LIGHTER_MAIN_BLUE);
          g.fillRect(trackRect.x, trackRect.y + trackRect.height / 2 - 3, trackRect.width, 6);
        }
      });
      this.add(slider);

    // ===== Label for the slider to show frequency =====
      sliderLabel = new JLabel("Speed " + slider.getValue() / 10.0 + " Hz", SwingConstants.CENTER);
      sliderLabel.setBounds(BUTTON_AREA_WIDTH, 5, SLIDER_WIDTH, 20);
      sliderLabel.setForeground(Color.WHITE);
      this.add(sliderLabel);

    // ===== Initialize Clock =====
      clock = new FunkyClock(this::tick, this::updateUi, () -> clockSpeedTenthsHz / 10.0);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == bListRunning.get(0)) {
      // RUN
      if (ComputerMain.machineCode.length() == 0) {
          new FunkyError("You need to assemble some code before you can execute it");
          return;
      }
      clock.start();
      
    } else if (e.getSource() == bListRunning.get(1)) {
      // STEP
      if (ComputerMain.machineCode.length() == 0) {
          new FunkyError("You need to assemble some code before you can execute it");
          return;
      }
      if (clock.isRunning()) return;
    
      tick();
      updateUi();
    
    } else if (e.getSource() == bListRunning.get(2)) {
        // HALT
        clock.stop();
    } else if (e.getSource() == bListRunning.get(3)) {
      // RESET
      clock.stop();
      currentInstructionAddress = -1;
      FilePanel.scrollPane.setRunningLine(-1);
      runner.reset();
      infoPanel.update();
      PixelDisplay.reset();
      runner.getTextDisplay().reset();
      infoModulPanel.update();
      screenPanel.update();
    }
  }

  @Override
  public void stateChanged(ChangeEvent e) {
    clockSpeedTenthsHz = slider.getValue();
    sliderLabel.setText("Speed " + String.format("%.1f", clockSpeedTenthsHz / 10.0) + " Hz");
    infoPanel.update();
  }

  private void tick() {
    int executedAddress = runner.getPC(); // PC before step() advances it
    currentInstructionAddress = executedAddress > 1023 ? 0 : executedAddress;
    runner.step();
    int stop = runner.getStop();
    if (stop != 0) {
      clock.stop();
      SwingUtilities.invokeLater(() -> {
        if (stop == 1) {
          runner.reset();
          PixelDisplay.reset();
          runner.getTextDisplay().reset();
          infoModulPanel.update();
          new FunkyError("Invalid mashine code instruction was found\nThe program has been reset");
        } else {
          new done("Done halting");
        }
        updateUi();
      });
    }
  }

  private void updateUi() {
    int instructionAddress = currentInstructionAddress;
    if (instructionAddress >= 0 && instructionAddress < ComputerMain.highLigter.size()) {
      FilePanel.scrollPane.setRunningLine(ComputerMain.highLigter.get(instructionAddress));
    } else {
      FilePanel.scrollPane.setRunningLine(-1);
    }
    infoPanel.update();
    infoModulPanel.update();
    screenPanel.update();
    repaint();
  }
}