import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day12 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day12.txt");
    public static void main(String[] args) throws java.io.IOException {
        String[] input = Files.readString(path).split("\n\n");
        /*char[][][] shapes = Arrays.stream(Arrays.copyOfRange(input, 0, input.length-1))
        .map(s -> Arrays.stream(s.substring(3).split("\n")).map(r -> r.toCharArray()).
        toArray(char[][]::new)).toArray(char[][][]::new);
        int[] size = Arrays.stream(shapes).map(s -> Arrays.stream(s).map(r -> new String(r)).reduce((a, c) -> a+c).get())
        .mapToInt(s -> (int) Arrays.stream(s.split("")).filter(ch -> ch.equals("#")).count()).toArray();*/
        int[][] regions = Arrays.stream(input[input.length-1].split("\n"))
        .map(r -> Arrays.stream(r.split("x|:\s|\s")).mapToInt(Integer::parseInt)
        .toArray()).toArray(int[][]::new);
        long c = 0; 
        for (int[] r : regions) {
            if (Arrays.stream(Arrays.copyOfRange(r, 2, r.length)).sum()*9 
                <= r[0]*r[1]) c++;
        }
        IO.println(c);
    }
}
