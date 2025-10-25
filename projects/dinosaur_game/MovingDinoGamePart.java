import static java.util.Collections.synchronizedSet;
import java.util.HashSet;
import java.util.Set;

public abstract class MovingDinoGamePart extends DinoGamePart implements Iterable<ImagePart> {

    private final Set<ImagePart> inGame = synchronizedSet(new HashSet<>());
    private final Set<ImagePart> toRemove = new HashSet<>();

    private void manageGameObjs() {
        inGame.removeAll(toRemove);
        toRemove.clear();
        if (Math.random() > getP()) return;
        inGame.add(makeGameObj());
        inGame.remove(null);
    }

    @Override
    protected void doStuff() {
        synchronized(inGame) {
            for (ImagePart part: inGame) {
                part.move(getDX(), 0);
                if (part.x()+part.w < 0) toRemove.add(part);
            }
        }
        manageGameObjs();
    }

    @Override
    public java.util.Iterator<ImagePart> iterator() {
        return inGame.iterator();
    }

    protected void clear() {inGame.clear();}

    protected abstract double getP();

    protected abstract int getDX();

    protected abstract ImagePart makeGameObj();

}
