
import java.awt.*;
import java.awt.image.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Background extends JPanel{
    //will be changed to a more sensible value later
    //not sure if it should be an int or double
    @SuppressWarnings("unused")
    private static final double minObstGap = 0;
    private static final double maxObstGap = 0;
    private final List<Obstacle> obstacles = new ArrayList<>();
    private final Score score;
    private final CloudStuff clouds;

    public Background() {
        score = new Score();
        clouds = new CloudStuff();
        initGround();
        setFocusable(true);
    }

    private void initGround() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        var d = getSize();
        g.setColor(Color.GRAY);
        g.fillRect(0,3*d.height/4, d.width, d.height/4);
        g.drawImage(new BufferedImage(100,100,BufferedImage.TYPE_INT_RGB),0,0,new JLabel(new ImageIcon("imgs/cactus.png")));
    }

    @SuppressWarnings("unused")
    private void displayObstacle() {
        
    }
}

