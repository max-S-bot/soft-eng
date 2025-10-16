
import java.awt.*;
import java.util.*;
import javax.swing.*;


public class DinoGame extends JPanel{

    //not sure if it should be an int or double
    private static final int minObstGap = 500;
    private static final int maxObstGap = 1000;

    private final Score score;

    public DinoGame() {
        this.score = new Score();
        this.add(score);
        //this.setLayout(null);
        initGround();
        setFocusable(true);
        //this.add(new JLabel(new ImageIcon("projects/dinosaur_game/imgs/cloud.png")));
    }

    private void initGround() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //drawClouds(g);
        var d = getSize();
        g.setColor(Color.GRAY);
        g.fillRect(0,3*d.height/4, d.width, d.height/4);
        g.drawImage(new ImageIcon("projects/dinosaur_game/imgs/cactus.png").getImage(),0,3*d.height/4-200,200,200,this);
    }

    private void drawClouds(Graphics g) {
        for (Map.Entry<Image,Point> cloud : CloudStuff.clouds.entrySet()) {
            final Point p = cloud.getValue();
            final Image img = cloud.getKey();
            g.drawImage(img,p.x,p.y,CloudStuff.CloudW,CloudStuff.CloudH,this);
        }
    }

    @SuppressWarnings("unused")
    private void displayObstacle() {
        
    }
}

