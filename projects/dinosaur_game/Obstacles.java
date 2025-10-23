import java.awt.Image;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class Obstacles {

    private static final int DELAY = 200;
    private static final double P = .1;

    private static final String PATH_START = "projects/dinosaur_game/imgs";
    private static final Image[] OBSTS = {
        new ImageIcon(PATH_START + "cactus.png").getImage(),
        new ImageIcon(PATH_START + "cacti.png").getImage(),
        new ImageIcon(PATH_START + "high_pter.png").getImage(),
        new ImageIcon(PATH_START + "low_pter.png").getImage(),
        new ImageIcon(PATH_START + "med_pter.png").getImage()
    };
    private final int NUM_OBSTS = OBSTS.length;


    private final int[] ws;
    private final int[] hs;

    private final Timer timer = new Timer();
    private final int startX;
    private final int groundH;
    public final Set<Obstacle> obstacles = new HashSet<>();

    public Obstacles(int w, int groundH) {
        this.startX = w;
        this.groundH = groundH;
        ws = new int[] {};
        hs = new int[] {};
        handlePosition();
    }

    public void addObst() {
        if (obstacles.size()>10) return;
        if (Math.random()>P) return;
        final int randInd = (int) (Math.random()*NUM_OBSTS);
        final Point p = new Point(startX,groundH);
        final Image img = OBSTS[randInd];
        final int w = ws[randInd];
        final int h = hs[randInd];
        final Obstacle o = new Obstacle(img,w,h,p);
        obstacles.add(o);
    }

    public static record Obstacle(Image img, int w, int h, Point p) {}

    private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (Obstacle o : obstacles) {
                    o.p().x -= 1;
                    if (o.p().x+o.w<0) obstacles.remove(o);
                }
                addObst();
            }
        },0,DELAY);
    }

    public void endGame() {
        obstacles.clear();
        timer.cancel();
    }

    public void newGame() {
        handlePosition();
    }
}

