public class CollisionChecker {

    private final Dino dino;
    private final Obstacles obstacles;

    public CollisionChecker(Dino dino, Obstacles obstacles) {
        this.dino = dino;
        this.obstacles = obstacles;
    }

    public boolean colliding() {
        for (Obstacles.Obstacle o: obstacles) {
            
        }
        return false;
    }
}
