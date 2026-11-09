import cv2
import numpy as np

def video_to_boolean_frames(video_path, size=(128, 128), threshold=127):
    """
    Converts a black-and-white video into a list of 128x128 boolean frames.

    True  = white pixel
    False = black pixel
    """

    cap = cv2.VideoCapture(video_path)

    if not cap.isOpened():
        raise ValueError("Could not open video file")

    boolean_frames = []

    while True:
        ret, frame = cap.read()
        if not ret:
            break

        # Convert to grayscale
        gray = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)

        # Resize to 128x128
        resized = cv2.resize(gray, size, interpolation=cv2.INTER_AREA)

        # Convert grayscale to black/white using threshold
        # Pixels closer to white → True, closer to black → False
        boolean_frame = (resized > threshold)

        # Convert numpy array to Python list of lists
        boolean_frames.append(boolean_frame.tolist())

    cap.release()
    return boolean_frames


# Example usage





if __name__ == "__main__":
    video_path = "C:\\Users\\melvi\\OneDrive\\Dokument\\mineFunkComputer\\Minecraft-Computer-Java\\assets\\Bad_Apple.mp4"
    frames = video_to_boolean_frames(video_path)

    print(f"Total frames processed: {len(frames)}")
    print(f"Frame shape: {len(frames[0])} x {len(frames[0][0])}")
    print(f"Sample pixel value: {frames[0][0][0]}")




with open("frames7.bin", "wb") as f:
    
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