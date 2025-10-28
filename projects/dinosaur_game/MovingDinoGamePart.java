import java.awt.Graphics;
import java.util.HashSet;
import java.util.Set;

public abstract class MovingDinoGamePart implements DinoGamePart {

    private final Set<ImagePart> inGame = new HashSet<>();
    private final Set<ImagePart> toRemove = new HashSet<>();

    private void manageGameObjs() {
        inGame.removeAll(toRemove);
        toRemove.clear();
        if (Math.random() > getP()) return;
        ImagePart part = makeGameObj();
        if (part != null) inGame.add(part);
    }

    @Override
    public void draw(Graphics g, DinoGame game) {
        for (ImagePart p: inGame) {
            p.draw(g, game);
        }
    }

    @Override
    public void update() {
        inGame.stream().parallel()
        .forEach(p -> {
            p.move(getDX(), 0);
            if (p.x()+p.w < 0) toRemove.add(p);
        });
        manageGameObjs();
    }

    public java.util.stream.Stream<ImagePart> stream() {
        return inGame.stream();
    }

    protected void clear() {inGame.clear();}

    protected abstract double getP();

    protected abstract int getDX();

    protected abstract ImagePart makeGameObj();

}
