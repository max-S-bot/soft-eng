import java.awt.Image;
import javax.swing.ImageIcon;

public class CloudStuff extends MovingDinoGamePart {

    private static final String CLOUD_PATH = "projects/dinosaur_game/imgs/cloud.png";
    public static final Image IMG = new ImageIcon(CLOUD_PATH).getImage();
    private static final int DX = -1;
    
    private static final int DELAY = 60;
    private static final double P = .007;

    private final int startX;
    private final int yRange;
    public final int w;
    public final int h;

    public CloudStuff(int w, int yRange, int h) {
        this.h = h/8;
        this.w = w/10;
        this.startX = w;
        this.yRange = yRange-this.h;
    }

    @Override
    protected ImagePart makeGameObj() {
        return new ImagePart(startX, randY(), w , h, IMG);
    }

    private int randY() {
        return (int) (Math.random()*yRange);
    }

    @Override
    protected int getDelay() {return DELAY;}

    @Override
    protected double getP() {return P;}

    @Override
    protected int getDX() {return DX;}
}
