import java.util.*;
import javax.swing.*;
import java.awt.Point;

public enum Obstacle {
    CACTUS("projects/dinosaur_game/imgs/cactus.png",200,200),
    CACTI("",0,0),
    LOW_PTER("",0,0),
    MED_PTER("",0,0),
    HI_PTER("",0,0);


    private final String img;
    private final int width;
    private final int height;
    public final int x;
    public int y;

    private static final Obstacle[] obstacles = Obstacle.values();

    private static final List<ImageIcon> inGameObsts = new ArrayList<>();

    private Obstacle(String img, int width, int height) {
        this.img = img;
        this.width = width;
        this.height = height;
        this.x = 0;
        this.y = 
    }

    public static  getRand() {
        inGameObsts.add();
        return inGameObsts.getLast();
    }
}
