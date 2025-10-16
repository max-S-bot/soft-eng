import java.util.Timer;
import java.util.TimerTask;

class Score extends java.awt.TextArea {

    private int maxScore = 0;
    private int score = 0;
    private Timer timer;

    public Score() {
        super(format(0),2,5,SCROLLBARS_NONE);
        setEditable(false);
        setupScore();
    }

    private void setupScore() {
        timer = new Timer();
        handleScore();
    }

    private void handleScore() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                setText();
                score++;
            }
        },0,200);
    }

    private static String format(int s) {
        //staying true to 5 digit max score
        return String.format("%05d",s % (int)1e5);
    }

    public void endGame() {
        timer.cancel();
        maxScore = Math.max(score, maxScore);
        score = 0;
    }

    private void setText() {
        setText(format(maxScore)+"\n"+format(score));
    }

    //for clarity
    public void newGame() {setText();}

    public int getScore() {return score;}
}
