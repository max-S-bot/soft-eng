import static java.lang.Math.*;
import java.nio.file.Files;
import java.nio.file.Path;
import  static java.util.Arrays.*;
import java.util.stream.*;

/* three things that could be wrong:
 *  1. the creation of rg // this is the weirdest part
 *  2. creation of corners // this is pretty straightforward, so probably not
 *  3. algorithm for inRange // this also seems simple, though not as much as corners
 * functionality of everthing else 
 * is guaranteed by the fact that the 
 * solution for part one works. 
*/

public class Day9 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day9.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path)
            .map(p -> stream(p.split(","))
                .mapToInt(Integer::parseInt)
                .toArray())
            .toArray(int[][]::new);
        var rg = stream(data).gather(Gatherers.windowSliding(2))
            .map(ps -> {
                int[] p = ps.get(0), q = ps.get(1);
                return p[0] == q[0] ? 
                IntStream.rangeClosed(min(p[1], q[1]), max(p[1], q[1]))
                    .mapToObj(i -> new int[] {p[0], i}) :
                IntStream.rangeClosed(min(p[0], q[0]), max(p[0], q[0]))
                    .mapToObj(i -> new int[] {i, p[1]});
            }).flatMap(s -> s).toArray(int[][]::new);
        long max = 0;
        long maxGreen = 0;
        for (int i=0; i<data.length; i++) {
            for (int j=i+1; j<data.length; j++) {
                int[][] otherCorners = {{data[i][0], data[j][1]}, {data[j][0], data[i][1]}};
                long area = (long) (abs(data[i][0]-data[j][0])+1)*(abs(data[i][1]-data[j][1])+1);
                if (inRange(otherCorners, rg))
                    maxGreen = max(area, maxGreen);
                max = max(area, max);
            }
        }
        IO.println(max);
        IO.println(maxGreen);
    }

    // this method is wrong
    private static boolean inRange(int[][] corners, int[][] rg) {
        boolean bool = true;
        for (int[] c : corners) {
            Boolean[] udlr = new Boolean[4]; 
            fill(udlr, false);
            for (int[] t : rg) {
                if (t[0] == c[0] && t[1] >= c[1]) 
                    udlr[0] = true;
                if (t[0] == c[0] && t[1] <= c[1])
                    udlr[1] = true;
                if (t[0] <= c[0] && t[1] == c[1]) 
                    udlr[2] = true;
                if (t[0] >= c[0] && t[1] == c[1])
                    udlr[3] = true;
            }
            bool = bool && stream(udlr).reduce(Boolean::logicalAnd).get();
        }
        return bool;
    }
}