import java.awt.Image;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class CloudStuff {

    public static final int W = 300;
    public static final int H = 200;


    public final Set<Cloud> clouds = new HashSet<>();
    private final Timer timer;

    public CloudStuff() {
        timer = new Timer();
        handlePosition();
    }

    private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (Cloud c : clouds) {
                    c.p().x -= 1;
                }
            }
        },0,200);
    }

    public void endGame() {
        clouds.clear();
        timer.cancel();
    }

    public void newGame() {
        handlePosition();
    }

    public void addCloud() {
        final Image img = new ImageIcon("imgs/cloud.png").getImage();
        clouds.add(new Cloud(img, new Point()));
    }

    public static record Cloud(Image img, Point p) {}
}
