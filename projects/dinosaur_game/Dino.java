import java.awt.Image;
import javax.swing.ImageIcon;

public class Dino extends DinoGamePart {

    public static final String DINO_PATH = "projects/dinosaur_game/imgs/dino.png";
    public static final Image IMG = new ImageIcon(DINO_PATH).getImage();
    public static final int DELAY = 45;
    private static final int DY = 5;

    public final ImagePart part;
    private final int minH;
    private final int maxH;
    private int dy = -DY;

    public Dino(int w, int groundY, int h) {
        maxH = h/3;
        minH = groundY-h/6;
        part = new ImagePart(w/13, minH, w/13, h/6, IMG);
    }

    @Override
    protected void doStuff() {
        if (part.y() < maxH) dy = DY;
        part.move(0, dy);
        if (part.y() >= minH) {
            dy = -DY;
            stopDoingStuff();
        }
    }

    public void jump() {
        startDoingStuff();
    }

    @Override
    protected int getDelay() {return DELAY;}
    
}
