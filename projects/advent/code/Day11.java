import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day11 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day11.txt");
    public static void main(String[] args) throws java.io.IOException {
        String[][] lines = Files.lines(path).map(l -> l.split(" |: ")).toArray(String[][]::new);
        IO.println(doLineCount(lines, "you"));
        //long c = fancyDoLine(lines, "svr", false, false);
        //IO.println(c);
    }

    private static long fancyDoLine(String[][] lines, String cur, boolean dac, boolean fft) {
        if (cur.equals("out")) return dac && fft ? 1 : 0;
        int idx = findName(lines, cur);
        if (idx == -1) return 0;
        return Arrays.asList(lines[idx]).subList(1, lines[idx].length).stream().parallel()
        .mapToLong(l -> fancyDoLine(lines, l, dac || cur.equals("dac"), fft || cur.equals("fft"))).sum();
        /*long c = 0;
        for (int i=1; i<lines[idx].length; i++) 
            c += fancyDoLine(lines, lines[idx][i], dac || cur.equals("dac"), fft || cur.equals("fft"));
        return c;*/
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
