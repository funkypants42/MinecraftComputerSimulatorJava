import cv2
import numpy as np

def video_to_grayscale_frames(video_path, size=(128, 128)):
  cap = cv2.VideoCapture(video_path)

  if not cap.isOpened():
    raise ValueError("Could not open video file")

  gray_scale_frames = []
  try:
    while True:
      ret, frame = cap.read()
      if not ret:
        break

      gray = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
      resized = cv2.resize(gray, size, interpolation=cv2.INTER_AREA)
      gray_scale_frames.append(resized.tolist())
  finally:
    cap.release()

  return gray_scale_frames


def gray_to_bin(gray_scale_frames):
  binary_frames = []

  for frame_index, frame in enumerate(gray_scale_frames):
    gray_frame = np.asarray(frame)
    if gray_frame.ndim != 2 or gray_frame.size == 0:
      raise ValueError(f"Frame {frame_index} must be a non-empty 2D grayscale image")

    blackest_pixel = int(gray_frame.min())
    whitest_pixel = int(gray_frame.max())
    median_pixel = int(np.median(gray_frame))
    midpoint = (blackest_pixel + whitest_pixel) / 2
    binary_frames.append((gray_frame > median_pixel).tolist())

  return binary_frames


if __name__ == "__main__":
  video_path = "C:\\Users\\melvi\\OneDrive\\Dokument\\DLudeIntro.mp4"
  gray_scale_frames = video_to_grayscale_frames(video_path)
  frames = gray_to_bin(gray_scale_frames)

  print(f"Total frames processed: {len(frames)}")
  if frames:
    print(f"Frame shape: {len(frames[0])} x {len(frames[0][0])}")
    print(f"Sample pixel value: {frames[0][0][0]}")

    with open("frames12.bin", "wb") as f:

      for frame in frames:
        byte = 0
        bit_count = 0

        for y in range(128):
          for x in range(128):
            byte = (byte << 1) | (1 if frame[y][x] else 0)
            bit_count += 1

            if bit_count == 8:
              f.write(bytes([byte]))
              byte = 0
              bit_count = 0