import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class Obstacles {

    private static final int DELAY = 200;

    public final Set<ObstWithLoc> obstacles = new HashSet<>();
    private final Timer timer = new Timer();
    private final int startX;
    private final int groundH;

    /*
    this will take the dimensions of the game as
    params so that the initial position can be determined
    in this class instead of the game class
    */
    public Obstacles(int w, int groundH) {
        this.startX = w;
        this.groundH = groundH;
        handlePosition();
    }

    public void addObst() {
        final Obstacle o = Obstacle.randObst();
        obstacles.add(new ObstWithLoc(o, new Point(startX,groundH)));
    }

    public static enum Obstacle {
        CACTUS("projects/dinosaur_game/imgs/cactus.png", 200, 200),
        CACTI("", 0, 0),
        LOW_PTER("", 0, 0),
        MED_PTER("", 0, 0),
        HI_PTER("", 0, 0);

        public final java.awt.Image img;
        public final int w;
        public final int h;

        private static final Obstacle[] obstacles = Obstacle.values();
        private static final int numObsts = obstacles.length;

        private Obstacle (String img, int width, int height) {
            this.img = new javax.swing.ImageIcon(img).getImage();
            this.w = width;
            this.h = height;
        }

        public static Obstacle randObst () {
            final int randInd = (int) (Math.random()*numObsts);
            return obstacles[randInd];
        }
    }

    public static record ObstWithLoc(Obstacle o, Point p) {}

        private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (ObstWithLoc o : obstacles) {
                    o.p().x -= 1;
                    if (o.p().x+o.o.w<0) obstacles.remove(o);
                }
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

