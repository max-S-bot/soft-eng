import static java.lang.Math.*;
import java.nio.file.Files;
import java.nio.file.Path;
import  java.util.*;
import static java.util.Arrays.*;

public class Day9 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day9.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path)
            .map(p -> stream(p.split(","))
                .mapToInt(Integer::parseInt)
                .toArray())
            .toArray(int[][]::new);
        Set<Integer> xSet = new HashSet<>();
        Set<Integer> ySet = new HashSet<>();
        for (int[] p : data) {
            xSet.add(p[0]);
            ySet.add(p[1]);
        }
        List<Integer> xs = new ArrayList<>(xSet);
        List<Integer> ys = new ArrayList<>(ySet);
        Collections.sort(xs);
        Collections.sort(ys);
        for (int[] p : data) {
            p[0] = xs.indexOf(p[0]);
            p[1] = ys.indexOf(p[1]);
        }
        var rg = new java.util.ArrayList<int[]>() {{
            for (int n=0; n<data.length; n++) {
                int[] p = data[n], q = data[(n+1)%data.length];
                int[] ranges = p[0] == q[0] ? 
                new int[] {p[0], q[0], min(p[1], q[1]), max(p[1], q[1])} :
                new int[] {min(p[0], q[0]), max(p[0], q[0]), p[1], q[1]};
                for (int x=ranges[0]; x<=ranges[1]; x++)
                    for (int y=ranges[2]; y<=ranges[3]; y++)
                        add(new int[] {x, y});
            }
        }};
        long max = 0, maxGreen = 0;
        for (int i=0; i<data.length; i++) {
            for (int j=i+1; j<data.length; j++) {
                long area = (long) (abs(xs.get(data[i][0])-xs.get(data[j][0]))+1)*(abs(ys.get(data[i][1])-ys.get(data[j][1]))+1);
                if (area <= maxGreen) continue;
                max = max(area, max);
                if (allInRange(rg, data[i], data[i][0], data[j][1]) 
                && allInRange(rg, data[i], data[j][0], data[i][1]) 
                && allInRange(rg, data[j], data[i][0], data[j][1]) 
                && allInRange(rg, data[j], data[j][0], data[i][1]))
                    maxGreen = area;
            }
        }
        IO.println(max);
        IO.println(maxGreen);
    }

    private static boolean allInRange(List<int[]> rg, int[] p1, int... p2) {
        for (int x=Math.min(p1[0], p2[0]); x<=Math.max(p1[0], p2[0]); x++)
            for (int y=Math.min(p1[1], p2[1]); y<=Math.max(p1[1], p2[1]); y++)
                if (!inRange(rg, x, y))
                    return false;
        return true;
    }

    private static boolean inRange(List<int[]> rg, int... c) {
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
        return stream(udlr).reduce(Boolean::logicalAnd).get();
    }
}