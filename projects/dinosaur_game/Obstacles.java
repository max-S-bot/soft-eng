import java.awt.Point;
import java.util.LinkedList;
import java.util.List;


public class Obstacles {

    public final List<ObstWithLoc> obstacles = new LinkedList<>();

    public void addObst() {
        final Obstacle o = Obstacle.randObst();
        obstacles.add(new ObstWithLoc(o, new Point()));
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
}

