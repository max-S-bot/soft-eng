import java.awt.Image;
import java.awt.Point;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class Dino {
    public static final String DINO_PATH = "projects/dinosaur_game/imgs/dino.png";
    public static final Image img = new ImageIcon(DINO_PATH).getImage();
    public static final int DELAY = 200;

    private final Point p;
    public final int h;
    public final int w;
    private final Timer timer = new Timer();
    private final int maxH;

    public Dino(int w, int groundY, int h) {
        this.h = h/4;
        this.w = w/8;
        this.maxH = h/2;
        this.p = new Point(this.w,groundY-this.h);
    }

    public int x() {return p.x;}
    
    public int y() {return p.y;}

    public void jump() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (p.y<maxH) p.y += 1;
                else p.y -= 1;
                if (p.y>=h) timer.cancel();
            }
        },0,DELAY);
    }

    public void endGame() {timer.cancel();}
    
}
