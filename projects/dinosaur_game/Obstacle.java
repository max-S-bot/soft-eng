import java.util.*;
import javax.swing.*;

public enum Obstacle {
    CACTUS("imgs/cactus.png"),
    CACTI(""),
    LOW_PTER(""),
    MED_PTER(""),
    HI_PTER("");

    private final String img;

    private static final Obstacle[] obstacles = Obstacle.values();

    private static final List<JLabel> inGameObsts = new ArrayList<>();

    private Obstacle(String img) {
        this.img = img;
    }

    public static JLabel getRand() {
        inGameObsts.add(new JLabel(new ImageIcon(obstacles[(int)(Math.random()*obstacles.length)].img)));
        return inGameObsts.getLast();
    }
}
