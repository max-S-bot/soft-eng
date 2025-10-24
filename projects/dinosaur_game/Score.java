import java.awt.Color;
import java.awt.Font;

class Score extends DinoGamePart {
    public static final Color BACKGROUND = Color.WHITE;
    public static final Color COLOR = Color.BLACK;
    private static final int FONT_SIZE = 20;
    public static final Font FONT = new Font("Times New Roman",Font.BOLD,FONT_SIZE);
    private static final int DELAY = 200;

    private int maxScore = 0;
    private int score = 0;
    public final int x;
    public final int y;

    public Score(int w) {
        this.x = w - 5*FONT_SIZE;
        this.y = FONT_SIZE;
        startDoingStuff();
    }

    @Override
    protected void doStuff() {
        score++;
    }

    @Override
    public void endGame() {
        super.endGame();
        maxScore = Math.max(score, maxScore);
        score = 0;
    }

    public void newGame() {
        startDoingStuff();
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

    @Override
    protected int getDelay() {return DELAY;}
}
