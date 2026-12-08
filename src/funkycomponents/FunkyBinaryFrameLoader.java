package funkycomponents;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class FunkyBinaryFrameLoader {

  private final boolean[][][] frames;

  private static boolean[][][] load(String file, int width, int height) throws IOException {

    int bytes_per_frame = (width * height) / 8;
    List<boolean[][]> frames = new ArrayList<>();

    try (InputStream in = new BufferedInputStream(new FileInputStream(file))) {
      
      byte[] buffer = new byte[bytes_per_frame];

      while (readFrame(in, buffer)) {
        boolean[][] frame = new boolean[height][width];

        int pixelIndex = 0;

        for (int i = 0; i < bytes_per_frame; i++) {
          int b = buffer[i] & 0xFF;
          for (int bit = 7; bit >= 0; bit--) {
            int y = pixelIndex / width;
            int x = pixelIndex % width;
            frame[y][x] = ((b >> bit) & 1) == 1;
            pixelIndex++;
          }
        }
        frames.add(frame);
      }
    }
    return frames.toArray(new boolean[0][height][width]);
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

  public FunkyBinaryFrameLoader(String file, int width, int height) throws IOException {
    frames = load(file, width, height);
  }

  public boolean[][][] getFrames() {
    return frames;
  }
}
