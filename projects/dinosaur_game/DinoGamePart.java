import java.util.Timer;
import java.util.TimerTask;

public abstract class DinoGamePart {

    private Timer timer = new Timer();

    protected final void startDoingStuff() {
        timer.cancel();
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                doStuff();
            }
        }, 0, getDelay());
    }

    protected void stopDoingStuff() {
        timer.cancel();
    }

    /*
     * It's been brought to my attention that 
     * this is a suboptimal method name. Hear
     * me out, there's a good reason. It was 
     * originally called 'move', but that 
     * didn't make sense for Score,
     * which has the same shared timer structure 
     * as the other classes that extend this one,
     * but it uses it for slightly different stuff.
     * So I had to settle on 'doStuff'.
     */
    abstract protected void doStuff();

    public void endGame() {
        stopDoingStuff();
    }

    public void newGame() {
        startDoingStuff();
    }

    abstract protected int getDelay();
}
