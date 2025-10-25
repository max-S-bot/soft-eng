import java.awt.Image;
import javax.swing.ImageIcon;

public class Dino extends DinoGamePart {

    public static final String DINO_PATH = "projects/dinosaur_game/imgs/dino.png";
    public static final Image IMG = new ImageIcon(DINO_PATH).getImage();
    public static final int DELAY = 45;
    private static final int DY = 5;

    private final Point p;
    public final int h;
    public final int w;
    private final int y;
    private final int maxH;
    private int dy = -DY;

    public Dino(int w, int groundY, int h) {
        this.h = h/6;
        this.w = w/13;
        this.maxH = h/3;
        this.y = groundY-this.h;
        this.p = new Point(this.w, this.y);
    }

    public int x() {return p.x();}
    
    public int y() {return p.y();}

    @Override
    protected void doStuff() {
        if (p.y() < maxH) dy = DY;
        p.move(0, dy);
        if (p.y() >= y) {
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
