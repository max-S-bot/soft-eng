import java.awt.Image;
import java.awt.Point;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.ImageIcon;

public class CloudStuff {

    private static final String CLOUD_PATH = "projects/dinosaur_game/imgs/cloud.png";
    private static final int DELAY = 100;
    private static final double P = .01;

    public final List<Cloud> clouds = new LinkedList<>();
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
        final Image img = new ImageIcon(CLOUD_PATH).getImage();
        clouds.add(new Cloud(img, new Point(startX,randY())));
        System.out.println("new cloud!");
        System.out.println(clouds.getLast().p());
    }

    private int randY() {
        return (int) (Math.random()*yRange);
        
    }

    public static record Cloud(Image img, Point p) {}

    private void handlePosition() {
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                final List<Cloud> toRemove = new LinkedList<>();
                for (Cloud c : clouds) {
                    c.p().x -= 1;
                    if (c.p().x+w<0) toRemove.add(c);
                }
                for (Cloud c : toRemove) clouds.remove(c);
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
