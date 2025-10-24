import java.awt.Image;
import java.util.HashSet;
import java.util.Set;
import javax.swing.ImageIcon;

public class Obstacles extends DinoGamePart implements Iterable<Obstacles.Obstacle> {

    private static final int DELAY = 200;
    private static final double P = .01;
    private static final int MAX_OBSTS = 6;

    private final int startX;
    private final int groundH;
    private final Set<Obstacle> obstacles = new HashSet<>();
    private final Set<Obstacle> toRemove = new HashSet<>();

    public Obstacles(int w, int groundH) {
        this.startX = w;
        this.groundH = groundH;
        startDoingStuff();
    }

    public void manageObsts() {
        obstacles.removeAll(toRemove);
        toRemove.clear();
        if (obstacles.size()>MAX_OBSTS) return;
        if (Math.random()>P) return;
        final ObstInfo obst = ObstInfo.getRand();
        final Point p = new Point(startX,groundH);
        final Obstacle o = new Obstacle(obst.img,obst.w,obst.h,p);
        obstacles.add(o);
    }

    private enum ObstInfo {
        CACTUS("cactus", 20, 20),
        CACTI("cacti", 20, 20),
        PTER("pter", 20, 20);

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
        for (Obstacle o : obstacles) {
            o.p().move(-1,0);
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

