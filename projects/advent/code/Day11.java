import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day11 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day11.txt");
    public static void main(String[] args) throws java.io.IOException {
        String[][] lines = Files.lines(path).map(l -> l.split(" |: ")).toArray(String[][]::new);
        var head = doLine(lines, new NTree("you"));
        IO.println(countPaths(head));
    }

    private static long countPaths(NTree cur) {
        if (cur.name().equals("out")) return 1;
        long c = 0;
        for (NTree t : cur.outputs())
            c += countPaths(t);
        return c;
    } 

    private static NTree doLine(String[][] lines, NTree cur) {
        if (cur.name().equals("out")) return cur;
        int idx = findName(lines, cur.name());
        for (int i=1; i<lines[idx].length; i++) 
            cur.outputs().add(doLine(lines, new NTree(lines[idx][i])));
        return cur;
    }

    private static int findName(String[][] lines, String s) {
        for (int i=0; i<lines.length; i++)
            if (lines[i][0].equals(s)) 
                return i;
        return -1;
    }

    private static int[] findOutput(String[][] lines, String s) {
        for (int i=0; i<lines.length; i++)
            for (int j=1; j<lines[i].length; j++)
                if (lines[i][j].equals(s)) 
                    return new int[] {i, j};
        return null;
    }
}

record NTree (String name, Set<NTree> outputs) {
    NTree(String name) {this(name, new HashSet<>());}
}
