import java.util.ArrayList;
import java.util.List;

public enum Obstacle {
    CACTUS("projects/dinosaur_game/imgs/cactus.png",200,200),
    CACTI("",0,0),
    LOW_PTER("",0,0),
    MED_PTER("",0,0),
    HI_PTER("",0,0);


    public final java.awt.Image img;
    public final int w;
    public final int h;

    private static final Obstacle[] obstacles = Obstacle.values();

    public static final List<ObstWithLoc> inGame = new ArrayList<>();

    private Obstacle (String img, int width, int height) {
        this.img = new javax.swing.ImageIcon(img).getImage();
        this.w = width;
        this.h = height;
    }

    public static void newObst() {
        final int randIndex = (int) (obstacles.length*Math.random());
        inGame.add(new ObstWithLoc(obstacles[randIndex]));
    }

    public static class ObstWithLoc {
        public final Obstacle o;
        public final java.awt.Point p;
        public ObstWithLoc (Obstacle o) {
            this.o = o;
            this.p = new java.awt.Point();
        }
    }
}
