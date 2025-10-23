import java.awt.Image;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class CloudStuff {

    private static final String CLOUD_PATH = "projects/dinosaur_game/imgs/cloud.png";
    public static final Image IMG = new ImageIcon(CLOUD_PATH).getImage();
    
    private static final int DELAY = 80;
    private static final double P = .01;

    public final Set<Point> clouds = new HashSet<>();
    private final Timer timer = new Timer();
    private final int startX;
    private final int yRange;
    public final int w;
    public final int h;

    public CloudStuff(int w, int yRange, int h) {
        this.h = h/8;
        this.w = w/10;
        this.startX = w;
        this.yRange = yRange-this.h;
        handlePosition();
    }

    public void addCloud() {
        final Point p = new Point(startX,randY());
        clouds.add(p);
    }

    private int randY() {
        return (int) (Math.random()*yRange);
    }

    private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (final Point c : clouds) {
                    c.x -= 1;
                    if (c.x+w<0) clouds.remove(c);
                }
                tryToMakeCloud();
            }
        },0,DELAY);
    }

    private void tryToMakeCloud() {
        if (clouds.size()>10) return;
        if (Math.random()<P) addCloud();
    }

    public void endGame() {
        clouds.clear();
        timer.cancel();
    }

    public void newGame() {
        handlePosition();
    }
}
