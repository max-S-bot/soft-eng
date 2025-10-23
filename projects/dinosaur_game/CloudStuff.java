import java.awt.Image;
import java.util.HashSet;
import java.util.Set;
import javax.swing.ImageIcon;

public class CloudStuff extends DinoGamePart implements Iterable<Point> {

    private static final String CLOUD_PATH = "projects/dinosaur_game/imgs/cloud.png";
    public static final Image IMG = new ImageIcon(CLOUD_PATH).getImage();
    
    private static final int DELAY = 10; //80;
    private static final double P = .01;

    private final Set<Point> clouds = new HashSet<>();
    private final Set<Point> toRemove = new HashSet<>();
    private final int startX;
    private final int yRange;
    public final int w;
    public final int h;

    public CloudStuff(int w, int yRange, int h) {
        this.h = h/8;
        this.w = w/10;
        System.out.println(this.w);
        this.startX = w;
        this.yRange = yRange-this.h;
        startDoingStuff();
    }

    public void manageClouds() {
        System.out.println(toRemove);
        System.out.println(clouds.containsAll(toRemove));
        clouds.removeAll(toRemove);
        toRemove.clear();
        //if (clouds.size()>10) return;
        if (Math.random()>P) return;
        final Point p = new Point(startX,randY());
        clouds.add(p);
    }

    private int randY() {
        return (int) (Math.random()*yRange);
    }

    @Override
    protected void doStuff() {
        toRemove.clear();
        for (final Point c: clouds) {
            c.move(-1,0);
            if ((c.x()+w)<0) toRemove.add(c);
        }
        manageClouds();
    }

    @Override
    public void endGame() {
        super.endGame();
        clouds.clear();
    }

    public void newGame() {
        startDoingStuff();
    }

    @Override
    protected int getDelay() {return DELAY;}

    @Override
    public java.util.Iterator<Point> iterator() {
        return clouds.iterator();
    }
}
