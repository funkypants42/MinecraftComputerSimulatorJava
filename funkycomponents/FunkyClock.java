package funkycomponents;

import javax.swing.SwingUtilities;

public class FunkyClock {

  private volatile Thread workerThread;
  private volatile boolean running = false;
  private final Runnable STEP_ACTION;
  private final Runnable UI_UPDATE;
  private final java.util.function.Supplier<Double> FREQUENCY_HZ_SUPPLIER;
  private static final long UI_UPDATE_INTERVAL_NANOS = 33_333_333L;

  public FunkyClock(Runnable stepAction, Runnable uiUpdate, java.util.function.Supplier<Double> frequencyHzSupplier) {
    this.STEP_ACTION = stepAction;
    this.UI_UPDATE = uiUpdate;
    this.FREQUENCY_HZ_SUPPLIER = frequencyHzSupplier;
  }

  public void start() {
    if (running) return;
    running = true;

    workerThread = new Thread(() -> {
      Thread currentThread = Thread.currentThread();
      long nextStep = System.nanoTime();
      long nextUiUpdate = nextStep;

      try {
        while (running && workerThread == currentThread) {
          STEP_ACTION.run();

          long now = System.nanoTime();
          if (now >= nextUiUpdate) {
            SwingUtilities.invokeLater(UI_UPDATE);
            nextUiUpdate = now + UI_UPDATE_INTERVAL_NANOS;
          }

          double freqHz = FREQUENCY_HZ_SUPPLIER.get();
          long stepInterval = (long) (1_000_000_000.0 / freqHz);
          nextStep += stepInterval;

          long waitNanos = nextStep - System.nanoTime();
          if (waitNanos > 0) {
            java.util.concurrent.locks.LockSupport.parkNanos(waitNanos);
          } else {
            nextStep = System.nanoTime();
          }

          if (Thread.interrupted()) break;
        }
      } finally {
        if (workerThread == currentThread) {
          running = false;
        }
        SwingUtilities.invokeLater(UI_UPDATE);
      }
    });
    workerThread.start();
  }

  public void stop() {
    running = false;
    if (workerThread != null) workerThread.interrupt();
  }

  public boolean isRunning() {
    return running;
  }
}