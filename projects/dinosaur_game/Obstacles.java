import java.awt.Image;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.swing.ImageIcon;

public class Obstacles extends DinoGamePart implements Iterable<Obstacles.Obstacle> {

    private static final int DELAY = 100;
    private static final double P = .01;
    private static final int MAX_OBSTS = 6;
    private static final int DX = -10;

    private final int startX;
    private final int groundY;
    private final int minGap;
    private final int wMultiplier;
    private final int hMultiplier;
    private final List<Obstacle> obstacles = new LinkedList<>();
    private final Set<Obstacle> toRemove = new HashSet<>();

    public Obstacles(int w, int groundY, int h) {
        this.startX = w;
        this.groundY = groundY;
        this.minGap = w/MAX_OBSTS;
        this.wMultiplier = w/25;
        this.hMultiplier = h/10;
        startDoingStuff();
    }

    public void manageObsts() {
        obstacles.removeAll(toRemove);
        toRemove.clear();
        if (!obstacles.isEmpty()&&startX-obstacles.getLast().p.x()<minGap) {
            return;
        }
        if (Math.random()>P) return;
        final ObstInfo obst = ObstInfo.getRand();
        final int w = obst.w*wMultiplier;
        final int h = obst.h*hMultiplier;
        final Point p = new Point(startX,groundY-h);
        final Obstacle o = new Obstacle(obst.img, w, h, p);
        obstacles.add(o);
    }

    private enum ObstInfo {
        CACTUS("cactus", 1, 2),
        CACTI("cacti", 2, 2),
        PTER("pter", 1, 1);

        private static final String PATH_START = "projects/dinosaur_game/imgs/";
        private static final ObstInfo[] OBSTS = ObstInfo.values();
        private static final int NUM_OBSTS = OBSTS.length;

        public final Image img;
        public final int w;
        public final int h;

        private ObstInfo (String img, int w, int h) {
            this.img = new ImageIcon(PATH_START+img+".png").getImage();
            this.w = w;
            this.h = h;
        }

        private static ObstInfo getRand() {
            final int randInd = (int) (Math.random()*NUM_OBSTS);
            return OBSTS[randInd];
        }
    }

    public record Obstacle(Image img, int w, int h, Point p) {}

    @Override 
    protected void doStuff() {
        for (Obstacle o: obstacles) {
            o.p().move(DX, 0);
            if (o.p().x()+o.w<0) toRemove.add(o);
        }
        manageObsts();
    }

    @Override
    public void endGame() {
        super.endGame();
        obstacles.clear();
    }

    public void newGame() {
        startDoingStuff();
    }

    @Override
    protected int getDelay() {return DELAY;}

    @Override 
    public java.util.Iterator<Obstacle> iterator() {
        return obstacles.iterator();
    }
}

