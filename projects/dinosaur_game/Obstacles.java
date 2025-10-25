import java.awt.Image;
import javax.swing.ImageIcon;

public class Obstacles extends MovingDinoGamePart {

    private static final int DELAY = 50;
    private static final double P = .05;
    private static final int MAX_OBSTS = 2;
    private static final int DX = -10;

    private final int startX;
    private final int groundY;
    private final double minGap;
    private final int wMultiplier;
    private final int hMultiplier;
    private double distFromEnd;

    public Obstacles(int w, int groundY, int h) {
        this.startX = w;
        this.groundY = groundY;
        this.minGap = w/MAX_OBSTS;
        this.wMultiplier = w/25;
        this.hMultiplier = h/13;
        this.distFromEnd = startX;
    }

    @Override 
    protected void doStuff() {
        super.doStuff();
        distFromEnd += DX;
    }

    @Override
    protected ImagePart makeGameObj() {
        if (startX-distFromEnd<minGap) return null;
        distFromEnd = startX;
        final ObstInfo obst = ObstInfo.getRand();
        final int w = (int) obst.w*wMultiplier;
        final int h = (int) obst.h*hMultiplier;
        return new ImagePart(startX, groundY-h, w, h, obst.img);
    }

    private enum ObstInfo {
        CACTUS("cactus", 1, 1.98),
        CACTI("cacti", 1.8, 1.8),
        PTER("pter", 1, 1);

        private static final String PATH_START = "projects/dinosaur_game/imgs/";
        private static final ObstInfo[] OBSTS = ObstInfo.values();
        private static final int NUM_OBSTS = OBSTS.length;

        public final Image img;
        public final double w;
        public final double h;

        private ObstInfo (String img, double w, double h) {
            this.img = new ImageIcon(PATH_START+img+".png").getImage();
            this.w = w;
            this.h = h;
        }

        private static ObstInfo getRand() {
            final int randInd = (int) (Math.random()*NUM_OBSTS);
            return OBSTS[randInd];
        }
    }

    @Override
    public void newGame() {
        clear();
        super.newGame();
    }

    @Override
    protected int getDelay() {return DELAY;}

    @Override
    protected double getP() {return P;}

    @Override
    protected int getDX() {return DX;}

}