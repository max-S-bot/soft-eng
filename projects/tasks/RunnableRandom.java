public class RunnableRandom implements RunnableInt{
    private final int k;
    private int n;

    public RunnableRandom(int k) {
        this.k = k;
    }

    @Override
    public void run() {
        n = (int)(Math.random()*k);
    }

    public int getN() {return n;}

    @Override
    public int result() {return getN();}
}
