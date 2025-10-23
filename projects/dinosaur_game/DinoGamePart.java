import java.util.Timer;
import java.util.TimerTask;

public abstract class DinoGamePart {
    private final Timer timer = new Timer();

    public void startDoingStuff() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                doStuff();
            }
        }, 0, getDelay());
    }

    public void stopDoingStuff() {
        timer.cancel();
    }

    abstract protected void doStuff();

    public void endGame() {
        stopDoingStuff();
    }

    abstract protected int getDelay();
}
