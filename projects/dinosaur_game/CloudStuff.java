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
    private final Timer timer = new Timer();

    /*
    this will take the dimensions of the game as
    params so that the initial position can be determined
    in this class instead of the game class
    */
    public CloudStuff() {
        handlePosition();
    }

    private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                for (Cloud c : clouds) {
                    c.p().x -= 1;
                    if (c.p().x<0) clouds.remove(c);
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
