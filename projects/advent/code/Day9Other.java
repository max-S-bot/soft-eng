import static java.lang.Math.*;
import java.nio.file.Files;
import java.nio.file.Path;
import  java.util.*;
import static java.util.Arrays.*;

// too high: 3143017900
// also wrong: 2946126846
// too low: 172839020

/* three things that could be wrong:
 *  1. the creation of rg // this is the weirdest part
 *  2. creation of corners // this is pretty straightforward, so probably not
 *  3. algorithm for inRange // this also seems simple, though not as much as corners
 * functionality of everthing else 
 * is guaranteed by the fact that the 
 * solution for part one works. 
*/

public class Day9Other {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day9.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path)
            .map(p -> stream(p.split(","))
                .map(Integer::parseInt)
                .toList())
            .toList();
        var rg = new HashSet<Boundary>() {{
            for (int n=0; n<data.size(); n++) {
                List<Integer> p = data.get(n), q = data.get((n+1)%data.size());
                int[] ranges = p.get(0).equals(q.get(0)) ? 
                new int[] {p.get(0), q.get(0), min(p.get(1), q.get(1)), max(p.get(1), q.get(1))} :
                new int[] {min(p.get(0), q.get(0)), max(p.get(0), q.get(0)), p.get(1), q.get(1)};
                for (int x=ranges[0]; x<=ranges[1]; x++)
                    for (int y=ranges[2]; y<=ranges[3]; y++)
                        add(new Boundary(x, y, null));
            }
        }};
        long max = 0;
        long maxGreen = 0;
        for (int i=0; i<data.size(); i++) {
            for (int j=i+1; j<data.size(); j++) {
                long area = abs((long) (data.get(i).get(0)-data.get(j).get(0)+1)*(data.get(i).get(1)-data.get(j).get(1)+1));
                var corner = List.of(data.get(i).get(0), data.get(j).get(1));
                var otherCorner = List.of(data.get(j).get(0), data.get(i).get(1));
                if (true)
                    maxGreen = max(area, maxGreen);
                max = max(area, max);
            }
        }
        IO.println(max);
        IO.println(maxGreen);
    }

    private static boolean inRange(List<Integer> ps, Set<Boundary> rg) {
        Boolean[] udlr = new Boolean[4]; 
        int x = ps.get(0), y = ps.get(1);
        fill(udlr, false);
        for (var t : rg) {
            if (t.s() == Side.Top && t.x() == x && t.y() >= y) 
                udlr[0] = true;
            if (t.s() == Side.Bottom && t.x() == x && t.y() <= y)
                udlr[1] = true;
            if (t.s() == Side.Left && t.x() <= x && t.y() == y) 
                udlr[2] = true;
            if (t.s() == Side.Right && t.x() >= x && t.y() == y)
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




/*private static int[][] makeRG(int[][] data) {
        List<int[]> rg = new ArrayList<>(data.length);
        for (int n=0; n<data.length; n++) {
            int[] p = data[n], q = data[(n+1)%data.length];
            int[] ranges = p[0] == q[0] ? 
            new int[] {p[0], q[0], min(p[1], q[1]), max(p[1], q[1])} :
            new int[] {min(p[0], q[0]), max(p[0], q[0]), p[1], q[1]};
            for (int x=ranges[0]; x<=ranges[1]; x++)
                for (int y=ranges[2]; y<=ranges[3]; y++)
                    rg.add(new int[] {x, y});
        }
        return rg.toArray(int[][]::new);
    }*/
        /*stream(data).gather(Gatherers.windowSliding(2))
            .map(ps -> {
                int[] p = ps.get(0), q = ps.get(1);
                return p[0] == q[0] ? 
                IntStream.rangeClosed(min(p[1], q[1]), max(p[1], q[1]))
                    .mapToObj(i -> new int[] {p[0], i}) :
                IntStream.rangeClosed(min(p[0], q[0]), max(p[0], q[0]))
                    .mapToObj(i -> new int[] {i, p[1]});
            }).flatMap(s -> s).toArray(int[][]::new);*/
            //makeRG(data);
