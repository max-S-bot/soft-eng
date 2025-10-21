
import java.awt.*;
import javax.swing.*;


public class DinoGame extends JPanel{

    private final Score score;
    private final CloudStuff cStuff;
    private final Obstacles obstacles = new Obstacles();

    public DinoGame() {
        score = new Score();
        cStuff = new CloudStuff();
        initGame();
        setFocusable(true);
        //this.add(new JLabel(new ImageIcon("projects/dinosaur_game/imgs/cloud.png")));
    }

    private void initGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //drawClouds(g);
        drawScore(g);
        var d = getSize();
        g.setColor(Color.GRAY);
        g.fillRect(0,3*d.height/4, d.width, d.height/4);
        g.drawImage(new ImageIcon("projects/dinosaur_game/imgs/cactus.png").getImage(),0,3*d.height/4-200,200,200,this);
    }

    private void drawClouds(Graphics g) {
        for (CloudStuff.Cloud cloud : cStuff.clouds) {
            final Point p = cloud.p();
            final Image img = cloud.img();
            g.drawImage(img,p.x,p.y,CloudStuff.W,CloudStuff.H,this);
        }
    }

    private void drawScore(Graphics g) {
        g.drawChars(score.getChars(),0,score.NUM_CH,0,0);
    }

    private void drawObstacles(Graphics g) {
        //owl is an acronym
        for (Obstacles.ObstWithLoc owl : obstacles.obstacles) {
            Obstacles.Obstacle o = owl.o();
            g.drawImage(o.img,owl.p().x,owl.p().y,o.w,o.h,this);
        }
    }
}

