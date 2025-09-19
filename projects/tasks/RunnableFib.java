public class RunnableFib implements RunnableInt {
    private final java.util.List<Integer> cache = new java.util.ArrayList<>();
    private int curCalc;

    public RunnableFib() {firstHundredFib();}

    @Override
    public void run() {
        curCalc = (int) (Math.random()*101)+100;
        fib();
    }

    private void firstHundredFib() {
        cache.add(1); cache.add(1);
        for (int i=2; i<100; i++) {
            cache.add(cache.get(i-1)+cache.get(i-2));
        }
    }

    private void fib() {
        while (curCalc>=cache.size()) {
            cache.add(cache.get(cache.size()-1)+cache.get(cache.size()-2));
        }
    }

    
    public int getCurCalc() {return cache.get(curCalc);}

    @Override
    public int result() {return getCurCalc();}
}
