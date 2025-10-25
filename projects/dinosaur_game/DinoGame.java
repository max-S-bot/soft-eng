import java.awt.Graphics;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JFrame;

/*
 * I wanted to have this extend DinoGamePart,
 * but a class can't extend two classes and 
 * DinoGamePart needed to have an instance variable
 * (the timer).
 */
public class DinoGame extends javax.swing.JPanel {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dinosaur Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 450);
        //frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        frame.add(new DinoGame(frame.getSize()));
        frame.setVisible(true);
    }

    private static final int DELAY = 50;
    private final int LEEWAY = 10;

    private final java.awt.Dimension d;
    private final int groundY;
    private final int groundH;

    private final Score score;
    private final CloudStuff cStuff;
    private final Obstacles obstacles;
    private final Dino dino;
    private final SpaceListener listener;
    private Timer timer = null;
    private boolean inProgress = false;

    public DinoGame(java.awt.Dimension d) {
        this.d = d;
        groundY = 3*d.height/4;
        groundH = d.height/4;
        score = new Score(d.width);
        cStuff = new CloudStuff(d.width, d.height/3, d.height);
        obstacles = new Obstacles(d.width, groundY, d.height);
        dino = new Dino(d.width, groundY,d.height);
        dino.jump();
        listener = new SpaceListener(dino, this);
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        inProgress = true;
        addKeyListener(listener);
        cStuff.newGame();
        score.newGame();
        obstacles.newGame();
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                repaint();
                if (colliding()) {
                    endGame();
                }
            }
        }, 0, DELAY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGround(g);
        drawClouds(g);
        drawDino(g);
        drawScore(g);
        drawObstacles(g);
    }

    private void endGame() {
        inProgress = false;
        timer.cancel();
        dino.endGame();
        cStuff.endGame();
        obstacles.endGame();
        score.endGame();
    }

    private boolean colliding() {
        return java.util.stream.StreamSupport
        .stream(obstacles.spliterator(), true)
        .reduce(false, (b, o) ->
            b || dino.x() + dino.w
            > o.p().x() + LEEWAY 
            && dino.y() + dino.h 
            > o.p().y() + LEEWAY, 
        (x, y) -> x || y);
    }

    private void drawGround(Graphics g) {
        g.setColor(java.awt.Color.GRAY);
        g.fillRect(0, groundY, d.width, groundH);
    }

    @SuppressWarnings("static-access")
    private void drawClouds(Graphics g) {
        for (final Point c: cStuff) {
            g.drawImage(cStuff.IMG, c.x(), c.y(), cStuff.w, cStuff.h, this);
        }
    }

    private void drawDino(Graphics g) {
        g.drawImage(Dino.IMG, dino.x(), dino.y(), dino.w, dino.h, this);
    }

    private void drawScore(Graphics g) {
        g.setColor(Score.BACKGROUND);
        g.fillRect(score.x,0,d.width-score.x,2*score.y);
        g.setColor(Score.COLOR);
        g.setFont(Score.FONT);
        g.drawString(score.getMaxScore(),score.x,score.y);
        g.drawString(score.getScore(),score.x,2*score.y);
    }

    private void drawObstacles(Graphics g) {
        for (final Obstacles.Obstacle o: obstacles) {
            g.drawImage(o.img(), o.p().x(), o.p().y(), o.w(), o.h(), this);
        }
    }

    public boolean inProgress() {
        return inProgress;
    }
}

