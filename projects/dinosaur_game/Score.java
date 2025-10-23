import java.awt.Color;
import java.awt.Font;
import java.util.Timer;
import java.util.TimerTask;

class Score {
    public static final Color BACKGROUND = Color.WHITE;
    public static final Color COLOR = Color.BLACK;
    private static final int FONT_SIZE = 20;
    public static final Font FONT = new Font("Arial",Font.BOLD,FONT_SIZE);

    private int maxScore = 0;
    private int score = 0;
    private final Timer timer = new Timer();
    public final int x;
    public final int y;

    public Score(int w) {
        this.x = w - 5*FONT_SIZE;
        this.y = FONT_SIZE;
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

    public String getScore() {
        return format(score);
    }

    public String getMaxScore() {
        return format(maxScore);
    }
}
