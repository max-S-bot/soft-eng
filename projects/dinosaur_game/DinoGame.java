import java.awt.Dimension;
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

        // Use this to make the frame size to fit the components we put in it.
        //frame.pack();
        
        frame.add(new DinoGame(frame.getSize()));
        frame.setVisible(true);
    }

    private static final int DELAY = 50;

    private final Dimension d;
    private final int groundY;
    private final int groundH;

    private final Score score;
    private final CloudStuff cStuff;
    private final Obstacles obstacles;
    private final Dino dino;
    private final JumpListener dinoJumpListener;
    private Timer timer = null;

    public DinoGame(Dimension d) {
        this.d = d;
        groundY = 3*d.height/4;
        groundH = d.height/4;
        score = new Score(d.width);
        cStuff = new CloudStuff(d.width, d.height-2*groundH, d.height);
        obstacles = new Obstacles(d.width, d.height/2);
        dino = new Dino(d.width, groundY,d.height);
        dinoJumpListener = new JumpListener(dino);
        setFocusable(true);
        startGame();
    }

    private void startGame() {
        addKeyListener(dinoJumpListener);
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    repaint();
                }
        },0,DELAY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGround(g);
        drawClouds(g);
        drawDino(g);
        drawScore(g);
    }

    private void endGame() {
        removeKeyListener(dinoJumpListener);
        timer.cancel();
        dino.endGame();
        cStuff.endGame();
        obstacles.endGame();
        score.endGame();
    }

    private void drawGround(Graphics g) {
        g.setColor(java.awt.Color.GRAY);
        g.fillRect(0, groundY, d.width, groundH);
    }

    private void drawClouds(Graphics g) {
        for (final Point c: cStuff) {
            g.drawImage(cStuff.IMG, c.x(), c.y(), cStuff.w, cStuff.h, this);
        }
    }

    private void drawDino(Graphics g) {
        g.drawImage(dino.IMG, dino.x(), dino.y(), dino.w, dino.h, this);
    }

    private void drawScore(Graphics g) {
        g.setColor(score.BACKGROUND);
        g.fillRect(score.x,0,d.width-score.x,2*score.y);
        g.setColor(score.COLOR);
        g.setFont(score.FONT);
        g.drawString(score.getMaxScore(),score.x,score.y);
        g.drawString(score.getScore(),score.x,2*score.y);
    }

    private void drawObstacles(Graphics g) {
        for (final Obstacles.Obstacle o: obstacles) {
            g.drawImage(o.img(), o.p().x(), o.p().y(), o.w(), o.h(), this);
        }
    } 

}

