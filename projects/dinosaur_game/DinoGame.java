
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;


public class DinoGame extends JPanel {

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

    private final Score score = new Score();
    private final CloudStuff cStuff;
    private final Obstacles obstacles;
    private final Dino dino;
    private final Timer timer = new Timer();

    public DinoGame(Dimension d) {
        this.d = d;
        groundY = 3*d.height/4;
        groundH = d.height/4;
        cStuff = new CloudStuff(d.width, d.height-2*groundH, d.height);
        obstacles = new Obstacles(d.width, d.height/2);
        dino = new Dino(d.width, groundY,d.height);
        setFocusable(true);
        startGame();
    }

    private void startGame() {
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

    }

    private void drawGround(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, groundY, d.width, groundH);
    }

    private void drawClouds(Graphics g) {
        for (final Point c : cStuff.clouds) {
            g.drawImage(cStuff.IMG, c.x, c.y, cStuff.w, cStuff.h, this);
        }
    }

    private void drawDino(Graphics g) {
        g.drawImage(dino.img, dino.x(), dino.y(), dino.w, dino.h, this);
    }

    private void drawScore(Graphics g) {
        g.setColor(score.COLOR);
        g.setFont(score.FONT);
        g.drawString(score.getMaxScore(),d.width-100,20);
        g.drawString(score.getScore(),d.width-100,40);
    }

    private void drawObstacles(Graphics g) {
        for (final Obstacles.Obstacle o : obstacles.obstacles) {
            g.drawImage(o.img(),o.p().x,o.p().y,o.w(),o.h(),this);
        }
    } 

}

