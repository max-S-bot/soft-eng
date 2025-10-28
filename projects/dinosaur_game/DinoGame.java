import java.awt.Graphics;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JFrame;
import javax.swing.Timer;

public class DinoGame extends javax.swing.JPanel {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Dinosaur Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 450);
        //frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        frame.add(new DinoGame(frame.getSize()));
        frame.setVisible(true);
    }

    private static final int DELAY = 100;
    private static final double GRND_H_MUL = 1.0/4;
    private static final double GRND_Y_MUL = 3.0/4;

    private final int w;
    private final int h;
    private boolean inProgress = false;

    private final Set<ImagePart> parts = new HashSet<>();
    private final Set<ImagePart> toRemove = new HashSet<>();
    private final Score score;
    private final Dino dino;
    private final Timer timer = new Timer
    (DELAY, e -> repaint());

    public DinoGame(java.awt.Dimension d) {
        w = d.width;
        h = d.height;
        this.score = new Score(w);
        this.dino = new Dino(w, (int) (h*GRND_Y_MUL), h); 
        parts.add(dino);
        addKeyListener(new KeyListener(dino, this));
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGround(g);
        parts.stream().parallel()
        .forEach(p -> {
            if (p instanceof Obstacle && 
            dino.colliding((Obstacle) p)) {
                inProgress = false;
            }
            if (p.offScreen()) toRemove.add(p);
            p.draw(g, this);
        });
        score.draw(g, this);
        if (!inProgress) endGame();
        manageParts();
        
    }

    private void manageParts() {
        parts.removeAll(toRemove);
        toRemove.clear();
        Cloud c = Cloud.makeCloudOrNull(w, h);
        if (c != null) parts.add(c);
        Obstacle o = Obstacle.makeObstOrNull(w, (int)(h*GRND_Y_MUL), h);
        if (o != null) parts.add(o);
    }

    private void endGame() {
        parts.stream().parallel()
        .forEach(p -> {
            if (p instanceof Obstacle)
                toRemove.add(p);
        });
        manageParts();
        timer.stop();
        score.endGame();
    }

    public void newGame() {
        endGame();
        inProgress = true;
        timer.start();
    }

    private void drawGround(Graphics g) {
        g.setColor(java.awt.Color.GRAY);
        g.fillRect(0, (int) (h*GRND_Y_MUL), w, (int) (h*GRND_H_MUL));
    }

    public boolean inProgress() {
        return inProgress;
    }
}