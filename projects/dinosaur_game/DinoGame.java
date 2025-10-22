
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;


public class DinoGame extends JPanel {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dinosaur Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(800, 400);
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
        timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    repaint();
                }
            },0,DELAY);
        repaint();

    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGround(g);
        drawClouds(g);
        drawDino(g);

        //g.drawImage(new ImageIcon("projects/dinosaur_game/imgs/cactus.png").getImage(),0,groundY-200,200,200,this);
    }

    private void endGame() {

    }

    private void drawGround(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, groundY, d.width, groundH);
    }

    private void drawClouds(Graphics g) {
        for (CloudStuff.Cloud c : cStuff.clouds) {
            final Point p = c.p();
            final Image img = c.img();
            g.drawImage(img, p.x, p.y, cStuff.w, cStuff.h, this);
        }
    }

    private void drawDino(Graphics g) {
        g.drawImage(dino.img, dino.x(), dino.y(), dino.w, dino.h, this);
    }

    private void drawScore(Graphics g) {
        g.drawChars(score.chars(),0,score.NUM_CH,0,0);
    }

    private void drawObstacles(Graphics g) {
        //owl is an acronym 
        for (Obstacles.ObstWithLoc owl : obstacles.obstacles) {
            Obstacles.Obstacle o = owl.o();
            g.drawImage(o.img,owl.p().x,owl.p().y,o.w,o.h,this);
        }
    } 

}

