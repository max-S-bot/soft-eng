import java.util.Collection;

public class Obstacle extends ImagePart {

    private static final double P = .14;
    private static final int MAX_OBSTS = 2;
    private static final int DX = -20;

    private Obstacle(int w, int groundY, int h, ObstInfo o) {
        super(w, groundY -
        (int) (o.h*h/13), 
        (int) (o.w*w/25), 
        (int) (o.h*h/13), 
        o.img);
    }

    public static Obstacle makeObstOrNull(Obstacle last, int w, int groundY, int h) {
        boolean farEnough = last == null || w-last.x() > w/MAX_OBSTS;
        if (!farEnough || Math.random() > P) return null;
        return new Obstacle(w, groundY, h, ObstInfo.getRand());
    }

    public static void removeAll(Collection<ImagePart> parts) {
        parts.removeIf(p -> p instanceof Obstacle);
    }

    @Override
    int dx() {return DX;}

    @Override
    int dy() {return 0;}
}
