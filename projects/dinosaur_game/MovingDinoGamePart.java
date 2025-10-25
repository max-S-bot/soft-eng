import static java.util.Collections.synchronizedSet;
import java.util.HashSet;
import java.util.Set;

public abstract class MovingDinoGamePart<GameObj> extends DinoGamePart implements Iterable<GameObj> {

    private final Set<GameObj> inGame = synchronizedSet(new HashSet<>());
    private final Set<GameObj> toRemove = new HashSet<>();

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
            for (GameObj gO: inGame) {
                manageGameObj(gO);
            }
        }
        manageGameObjs();
    }

    protected void remove(GameObj gO) {
        toRemove.add(gO);
    }

    @Override
    public java.util.Iterator<GameObj> iterator() {
        return inGame.iterator();
    }

    protected int size() {return inGame.size();}

    protected void clear() {inGame.clear();}

    protected abstract double getP();

    protected abstract GameObj makeGameObj();

    protected abstract void manageGameObj(GameObj gO);

}
