package main;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import funkycomponents.FunkyError;

public class BinaryFrameLoader {

  private static final int WIDTH = 128;
  private static final int HEIGHT = 128;
  private static final int BYTES_PER_FRAME = (WIDTH * HEIGHT) / 8;

  public boolean[][][] frames;

  private static boolean[][][] load(String filePath) throws IOException {
    List<boolean[][]> frames = new ArrayList<>();

    try (InputStream in = new BufferedInputStream(new FileInputStream(filePath))) {
      
      byte[] buffer = new byte[BYTES_PER_FRAME];

      while (true) {
        int read = in.read(buffer);
        if (read < BYTES_PER_FRAME) break;

        boolean[][] frame = new boolean[HEIGHT][WIDTH];

        int pixelIndex = 0;

        for (int i = 0; i < BYTES_PER_FRAME; i++) {
          int b = buffer[i] & 0xFF;
          for (int bit = 7; bit >= 0; bit--) {
            int y = pixelIndex / WIDTH;
            int x = pixelIndex % WIDTH;
            frame[y][x] = ((b >> bit) & 1) == 1;
            pixelIndex++;
          }
        }
        frames.add(frame);
      }
    }
    return frames.toArray(new boolean[0][HEIGHT][WIDTH]);
  }

  // Constructor
  public BinaryFrameLoader() {
    try {
        frames = load(WindowFrame.file);
    } catch (IOException e) {
        new FunkyError("Could not load file");
    }
  }
}






/* 
    Timer t = new Timer(33, e -> {
        //((Timer) e.getSource()).stop();
        if (currentFrame >= frames.length) {
            currentFrame = 0;
            //((Timer) e.getSource()).stop(); // stop at end
            return;
        }

        // Copy frame into pixelDisplay
        for (int y = 0; y < 128; y++) {
            for (int x = 0; x < 128; x++) {
                ComputerMain.pixelDisplay[127 - y][x] = frames[currentFrame][y][x];
            }
        }

        currentFrame++;
        repaint();
    });

//t.start();
/*/

  