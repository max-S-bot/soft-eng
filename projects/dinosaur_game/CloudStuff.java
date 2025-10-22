import java.awt.Image;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class CloudStuff {

    private static final String CLOUD_PATH = "projects/dinosaur_game/imgs/cloud.png";
    private static final int DELAY = 200;

    public final Set<Cloud> clouds = new HashSet<>();
    private final Timer timer = new Timer();
    private final int startX;
    private final int lowerY;
    private final int upperY;
    public final int w;
    public final int h;

    public CloudStuff(int w, int groundH, int h) {
        this.startX = w;
        this.lowerY = groundH;
        this.upperY = h;
        this.w = w/10;
        this.h = h/8;

        handlePosition();
    }

    public void addCloud() {
        final Image img = new ImageIcon(CLOUD_PATH).getImage();
        clouds.add(new Cloud(img, new Point(startX,randY())));
    }

    private int randY() {
        final int dif = upperY - lowerY;
        return (int) (Math.random()*dif) + lowerY;
    }

    public static record Cloud(Image img, Point p) {}

        private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (Cloud c : clouds) {
                    c.p().x -= 1;
                    if (c.p().x+w<0) clouds.remove(c);
                }
                if (clouds.size()<5) addCloud();
            }
        },0,DELAY);
    }

    public void endGame() {
        clouds.clear();
        timer.cancel();
    }

    public void newGame() {
        handlePosition();
    }
}
