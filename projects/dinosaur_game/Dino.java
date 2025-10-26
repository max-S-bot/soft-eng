import java.awt.Image;
import javax.swing.ImageIcon;

public class Dino extends ImagePart {

    private static final String DINO_PATH = "projects/dinosaur_game/imgs/dino.png";
    private static final Image IMG = new ImageIcon(DINO_PATH).getImage();
    private static final int DY = 5;
    private static final int LEEWAY = 8;

    private final int minH;
    private final int maxH;
    private int dy = -DY;
    private boolean jumping = false;

    public Dino(int w, int groundY, int h) {
        super(w/13, groundY-h/6, w/13, h/6, IMG);
        maxH = h/3;
        minH = groundY-h/6;
    }

    public boolean colliding(Obstacles obstacles) {
        return obstacles.stream()
        .parallel()
        .reduce(false, (b, o) -> 
            b || o.x() + o.w 
            > x() + LEEWAY 
            && x() + w 
            > o.x() + LEEWAY 
            && y() + h 
            > o.y() + LEEWAY, 
        (x, y) -> x || y);
    }

    @Override
    public void update() {
        if (!jumping) return;
        if (y() < maxH) dy = DY;
        move(0, dy);
        if (y() >= minH) {
            dy = -DY;
            jumping = false;
        }
    }

    public void startJumping() {
        jumping = true;
    }
    
}
