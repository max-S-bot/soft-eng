

public class CollisionChecker {

    private final Dino dino;
    private final Obstacles obstacles;

    public CollisionChecker(Dino dino, Obstacles obstacles) {
        this.dino = dino;
        this.obstacles = obstacles;
    }

    public boolean colliding() {
        return java.util.stream.StreamSupport
        .stream(obstacles.spliterator(), true)
        .reduce(false, (b, o) -> {
            
            return b;
        }, (x, y) -> x || y);
    }
}
