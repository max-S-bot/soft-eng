import java.util.Timer;
import java.util.TimerTask;

class Score {
    private int maxScore = 0;
    private int score = 0;
    private final Timer timer = new Timer();

    public Score() {
        handleScore();
    }

    private void handleScore() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                score++;
            }
        },0,200);
    }

    public void endGame() {
        timer.cancel();
        maxScore = Math.max(score, maxScore);
        score = 0;
    }

    public void newGame() {
        handleScore();
    }

    private String format(int s) {
        //staying true to 5 digit max score
        return String.format("%05d",s % (int)1e5);
    }

    @Override
    public String toString() {
        System.out.println(score);
        return (format(maxScore)+"\n"+format(score));
    }
}
