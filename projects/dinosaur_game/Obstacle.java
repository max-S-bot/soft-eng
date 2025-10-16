import java.util.ArrayList;
import java.util.List;

public enum Obstacle {
    CACTUS("projects/dinosaur_game/imgs/cactus.png",200,200),
    CACTI("",0,0),
    LOW_PTER("",0,0),
    MED_PTER("",0,0),
    HI_PTER("",0,0);


    private final String img;
    private final int width;
    private final int height;

    private static final Obstacle[] obstacles = Obstacle.values();

    private static final List<ObstacleWithLoc> inGameObsts = new ArrayList<>();

    private Obstacle(String img, int width, int height) {
        this.img = img;
        this.width = width;
        this.height = height;
    }

    public static void getRand() {
        final int randIndex = (int) (obstacles.length*Math.random());
        inGameObsts.add(new ObstacleWithLoc(obstacles[randIndex]));
        
    }

    private static class ObstacleWithLoc {
        private final Obstacle o;
        private final java.awt.Point p = new java.awt.Point();
        public ObstacleWithLoc (Obstacle o) {
            this.o = o;
        }
    }
}
