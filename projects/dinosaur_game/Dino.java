import java.awt.Image;
import javax.swing.ImageIcon;

public class Dino extends ImagePart {

    private static final String DINO_PATH = "max-S-bot/projects/dinosaur_game/imgs/dino";
    private static final Image IMG = new ImageIcon(DINO_PATH + ".png").getImage();
    private static final int DY = 10;
    private static final int LEEWAY = 8;
    private static final Image NO_LEFT = 
    new ImageIcon(DINO_PATH + "NoL" + ".png").getImage();
    private static final Image NO_RIGHT = 
    new ImageIcon(DINO_PATH + "NoR" + ".png").getImage();

    private final int minH;
    private final int maxH;
    private int dy = 0;

    public Dino(int w, int groundY, int h) {
        super(2*w/13, groundY-h/6, w/13, h/6, IMG);
        maxH = h/3;
        minH = groundY-h/6;
    }

    public boolean colliding(Obstacle o) {
        return o.x() + o.w 
            > x() + LEEWAY 
            && x() + w 
            > o.x() + LEEWAY 
            && y() + h 
            > o.y() + LEEWAY;
    }

    @Override
    void update() {
        if (dy == 0) {
            img = img == NO_RIGHT ?
            NO_LEFT : NO_RIGHT;
            return;
        }
        if (y() <= maxH) dy = DY;
        super.update();
        if (y() >= minH) dy = 0;
    }

    public void startJumping() {
        if (dy != 0) return;
        dy = -DY;
        img = IMG;
    }
    
    @Override
    int dx() {return 0;}

    @Override 
    int dy() {return dy;}

}
