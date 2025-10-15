
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;


public class DinoGame extends JPanel{
    //will be changed to a more sensible value later
    //not sure if it should be an int or double
    private static final double minObstGap = 500;
    private static final double maxObstGap = 0;
    private final List<Obstacle> obstacles = new ArrayList<>();
    private final Score score;
    private final CloudStuff clouds;

    public DinoGame() {
        score = new Score();
        clouds = new CloudStuff();
        initGround();
        setFocusable(true);
        this.add(new JLabel(new ImageIcon("imgs/cloud.png")));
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
        g.drawImage(new ImageIcon("projects/dinosaur_game/imgs/cactus.png").getImage(),0,3*d.height/4-200,200,200,this);
    }

    @SuppressWarnings("unused")
    private void displayObstacle() {
        
    }
}

