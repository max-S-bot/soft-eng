import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day11 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day11.txt");
    public static void main(String[] args) throws java.io.IOException {
        String[][] lines = Files.lines(path).map(l -> l.split(" |: ")).toArray(String[][]::new);
        IO.println(doLineCount(lines, "you"));
        IO.println(fancyDoLine(lines, new Params("svr", false, false)));
    }
    
    static Map<Params, Long> cache = new HashMap<>();
    private static long fancyDoLine(String[][] lines, Params args) {
        if (args.name().equals("out")) return args.dac() && args.fft() ? 1 : 0;
        if (cache.containsKey(args)) return cache.get(args);
        int idx = findName(lines, args.name());
        long c = 0;
        for (int i=1; i<lines[idx].length; i++)
            c += fancyDoLine(lines, new Params(lines[idx][i], args.dac() || args.name().equals("dac"), args.fft() || args.name().equals("fft")));
        cache.put(args, c);
        return c;
    }

    private static long doLineCount(String[][] lines, String cur) {
        if (cur.equals("out")) return 1;
        int idx = findName(lines, cur);
        long c = 0;
        for (int i=1; i<lines[idx].length; i++) 
            c += doLineCount(lines, lines[idx][i]);
        return c;
    }

    private static int findName(String[][] lines, String s) {
        for (int i=0; i<lines.length; i++)
            if (lines[i][0].equals(s)) 
                return i;
        return -1;
    }
}

record Params(String name, boolean dac, boolean fft) {}