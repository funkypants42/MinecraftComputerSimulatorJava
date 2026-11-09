package main;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import funkycomponents.FunkyError;
import main.pagepanelright.DontKnow;

public class BinaryFrameLoader {

  private static final int WIDTH = 128;
  private static final int HEIGHT = 128;
  private static final int BYTES_PER_FRAME = (WIDTH * HEIGHT) / 8;

  public boolean[][][] frames;

  private static boolean[][][] load(String filePath) throws IOException {
    List<boolean[][]> frames = new ArrayList<>();

    try (InputStream in = new BufferedInputStream(new FileInputStream(filePath))) {
      
      byte[] buffer = new byte[BYTES_PER_FRAME];

      while (readFrame(in, buffer)) {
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

  private static boolean readFrame(InputStream in, byte[] buffer) throws IOException {
    int offset = 0;
    while (offset < buffer.length) {
      int read = in.read(buffer, offset, buffer.length - offset);
      if (read < 0) {
        if (offset == 0) return false;
        throw new EOFException("Frame file ends with an incomplete frame");
      }
      offset += read;
    }
    return true;
  }

  // Constructor
  public BinaryFrameLoader() {
    try {
        frames = load(DontKnow.file);
    } catch (IOException e) {
        frames = new boolean[0][HEIGHT][WIDTH];
        new FunkyError("Could not load file");
    }
  }
}
