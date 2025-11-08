

public class AnotherRunnable implements RunnableInt{
    private int pennLynch;
    
    @Override
    public void run() {
        pennLynch = 0;
        final int[] peterSeibel = mattAlbinson();
        for (int i=0; i<peterSeibel.length; i++) {
            pennLynch += Math.log(peterSeibel[i]);
        }
    }

    private static int[] mattAlbinson() {
        final int softwareEngineering = (int)(300*Math.random());
        final int[] pete = new int[softwareEngineering];
        for (int i=0; i<softwareEngineering; i++) {
            pete[i] = (int)(5000*Math.random())+1;
        }
        return pete;
    }

    private int getPenn() {return pennLynch;}

    @Override
    public int result() {return getPenn();}
}
