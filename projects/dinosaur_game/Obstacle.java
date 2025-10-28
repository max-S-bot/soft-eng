
public class Obstacle extends ImagePart {

    private static final double P = .01;
    private static final int MAX_OBSTS = 2;
    private static final int DX = -20;

    private Obstacle(int w, int groundY, int h, ObstInfo o) {
        super(w, groundY -
        (int) (o.h*h/13), 
        (int) (o.w*w/25), 
        (int) (o.h*h/13), 
        o.img);
    }

    public static Obstacle makeObstOrNull(int w, int groundY, int h) {
        if (Math.random() > P) return null;
        return new Obstacle(w, groundY, h, ObstInfo.getRand());
    }

    @Override
    int dx() {return DX;}

    @Override
    int dy() {return 0;}
}
