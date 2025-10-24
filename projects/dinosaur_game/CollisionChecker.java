public class CollisionChecker {
    private final int LEEWAY = 10;

    private final Dino dino;
    private final Obstacles obstacles;

    public CollisionChecker(Dino dino, Obstacles obstacles) {
        this.dino = dino;
        this.obstacles = obstacles;
    }

    public boolean colliding() {
        return java.util.stream.StreamSupport
        .stream(obstacles.spliterator(), true)
        .reduce(false, (b, o) ->
            b || dino.x() + dino.w
            > o.p().x() + LEEWAY 
            && dino.y() + dino.h 
            > o.p().y() + LEEWAY, 
        (x, y) -> x || y);
    }
}
