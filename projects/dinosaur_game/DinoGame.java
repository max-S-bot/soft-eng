import java.awt.Graphics;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JFrame;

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

    private final int w;
    private final int h;
    private final int groundY;
    private final int groundH;

    private final Set<DinoGamePart> parts = new HashSet<>();
    private final Score score;
    private final Dino dino;
    private final Obstacles obstacles;
    private Timer timer = null;
    private boolean inProgress = false;

    public DinoGame(java.awt.Dimension d) {
        w = d.width;
        h = d.height;
        groundY = 3*h/4;
        groundH = h/4;
        this.score = new Score(w);
        parts.add(score);
        parts.add(new CloudStuff(w, h/3, h));
        this.obstacles = new Obstacles(w, groundY, h);
        parts.add(obstacles);
        this.dino = new Dino(w, groundY, h); 
        parts.add(dino);
        addKeyListener(new KeyListener(dino, this));
        setFocusable(true);
    }

    public void newGame() {
        inProgress = true;
        obstacles.newGame();
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                repaint();
                if (dino.colliding(obstacles)) {
                    endGame();
                }
            }
        }, 0, DELAY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGround(g);
        parts.stream().parallel()
        .forEach(part -> {
            part.draw(g, this);
            part.update();
        });
    }

    private void endGame() {
        inProgress = false;
        timer.cancel();
        score.endGame();
    }

    private void drawGround(Graphics g) {
        g.setColor(java.awt.Color.GRAY);
        g.fillRect(0, groundY, w, groundH);
    }

    public boolean inProgress() {
        return inProgress;
    }
}

