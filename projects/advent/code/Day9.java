import static java.lang.Math.*;
import java.nio.file.Files;
import java.nio.file.Path;
import  static java.util.Arrays.*;

public class Day9 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day9.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path)
            .map(p -> stream(p.split(","))
                .mapToInt(Integer::parseInt)
                .toArray())
            .toArray(int[][]::new);
        java.util.Set<Boundary> rg = new java.util.HashSet<Boundary>() {{
            for (int n=0; n<data.length; n++) {
                int[] p = data[n], q = data[(n+1)%data.length];
                int[] ranges = p[0] == q[0] ? 
                new int[] {p[0], q[0], min(p[1], q[1]), max(p[1], q[1])} :
                new int[] {min(p[0], q[0]), max(p[0], q[0]), p[1], q[1]};
                for (int x=ranges[0]; x<=ranges[1]; x++)
                    for (int y=ranges[2]; y<=ranges[3]; y++) {
                        // needs to be fixed to actually keep track of 
                        // sides
                        /*
                         */
                        add(new Boundary(x, y, Side.cur));
                    }
            }
        }};
        System.exit(0);
        long max = 0;
        long maxGreen = 0;
        for (int i=0; i<data.length; i++) {
            for (int j=i+1; j<data.length; j++) {
                long area = (long) (abs(data[i][0]-data[j][0])+1)*(abs(data[i][1]-data[j][1])+1);
                if (inRange(rg, data[i][0], data[j][1]) && inRange(rg, data[j][0], data[i][1]))
                    maxGreen = max(area, maxGreen);
                max = max(area, max);
            }
        }
        IO.println(max);
        IO.println(maxGreen);
    }

    private static boolean inRange(java.util.Set<Boundary> rg, int... c) {
        Boolean[] udlr = new Boolean[4]; 
        fill(udlr, false);
        for (Boundary t : rg) {
            if (t.s() == Side.Top && t.x() == c[0] && t.y() >= c[1]) 
                udlr[0] = true;
            if (t.s() == Side.Bottom && t.x() == c[0] && t.y() <= c[1])
                udlr[1] = true;
            if (t.s() == Side.Left && t.x() <= c[0] && t.y() == c[1]) 
                udlr[2] = true;
            if (t.s() == Side.Right && t.x() >= c[0] && t.y() == c[1])
                udlr[3] = true;
        }
        return stream(udlr).reduce(Boolean::logicalAnd).get();
    }
}

record Boundary(int x, int y, Side s) {}

enum Side {
    Top,
    Bottom,
    Left, 
    Right;

    static Side cur;
}