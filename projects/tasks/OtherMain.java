
import java.util.ArrayList;
import java.util.List;

public class OtherMain {
    public static void main(String[] args) {
        final List<RunnableInt> stuff = new ArrayList<>();
        final int confusingVariableName = (int)(Math.random()*40000000);
        for (int i=0; i<confusingVariableName; i++) {
            stuff.add(randomRunnable());
        }
        for (int i=0; i<confusingVariableName; i++) {
            stuff.get(i).run();
            System.out.println(stuff.get(i).result());
        }

    }

    public static RunnableInt randomRunnable() {
        final double anotherConfusingVarName = Math.random();
        if(anotherConfusingVarName<1/3) {
            return new RunnableFib();
        } else if(anotherConfusingVarName<2/3) {
            return new RunnableRandom((int)(58957579*Math.random()));
        } else {
            return new AnotherRunnable();
        }
    }
}
