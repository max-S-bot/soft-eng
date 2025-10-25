import java.awt.Image;
import javax.swing.ImageIcon;

public class Obstacles extends MovingDinoGamePart<Obstacles.Obstacle> {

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
    protected Obstacle makeGameObj() {
        if (startX-distFromEnd<minGap) return null;
        distFromEnd = startX;
        final ObstInfo obst = ObstInfo.getRand();
        final int w = obst.w*wMultiplier;
        final int h = obst.h*hMultiplier;
        final Point p = new Point(startX,groundY-h);
        return new Obstacle(obst.img, w, h, p);
    }

    @Override
    protected void manageGameObj(Obstacle o) {
        o.p().move(DX, 0);
        if (o.p().x()+o.w() < 0) remove(o);
        distFromEnd += DX/size();
    }

    private enum ObstInfo {
        CACTUS("cactus", 1, 2),
        CACTI("cacti", 2, 2),
        PTER("pter", 1, 1);

        private static final String PATH_START = "projects/dinosaur_game/imgs/";
        private static final ObstInfo[] OBSTS = ObstInfo.values();
        private static final int NUM_OBSTS = OBSTS.length;

        public final Image img;
        public final int w;
        public final int h;

        private ObstInfo (String img, int w, int h) {
            this.img = new ImageIcon(PATH_START+img+".png").getImage();
            this.w = w;
            this.h = h;
        }

        private static ObstInfo getRand() {
            final int randInd = (int) (Math.random()*NUM_OBSTS);
            return OBSTS[randInd];
        }
    }

    public record Obstacle(Image img, int w, int h, Point p) {}

    @Override
    public void newGame() {
        clear();
        super.newGame();
    }

    @Override
    protected int getDelay() {return DELAY;}

    @Override
    protected double getP() {return P;}

}