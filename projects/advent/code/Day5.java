import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day5 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day5.txt");
    public static void main(String[] args) throws java.io.IOException {
        var ranges = Arrays.stream(Files.readString(path).split("\n\n")[0]
        .split("\n")).map(rng -> Arrays.stream(rng.split("-"))
        .mapToLong(s -> Long.valueOf(s)).toArray()).toArray(long[][]::new);
        var ingredients = Arrays.stream(Files.readString(path).split("\n\n")[1]
        .split("\n")).mapToLong(Long::parseLong).toArray();
        long fresh = 0;
        for (long ing : ingredients) {
            for (var rng : ranges)
                if (ing>=rng[0] && ing<=rng[1]) {
                    fresh++;
                    break;
                }
        }
        IO.println(fresh);
        int lastLen;
        do {
            lastLen = ranges.length;
            for (int i=0; i<ranges.length; i++) {
                if (ranges[i] == null) continue;
                for (int j=i+1; j<ranges.length; j++) {
                    if (ranges[j] != null && 
                    ((ranges[j][0]<=ranges[i][0] && 
                    ranges[i][0] <= ranges[j][1]) || 
                    (ranges[j][1]>=ranges[i][1] && 
                    ranges[i][1] >= ranges[j][0]) ||
                    (ranges[i][0]<=ranges[j][0] && 
                    ranges[j][0] <= ranges[i][1]) ||
                    (ranges[i][1]>=ranges[j][1] && 
                    ranges[j][1] >= ranges[i][0]))) {
                        ranges[i] = new long[] {
                            Math.min(ranges[i][0], ranges[j][0]),
                            Math.max(ranges[i][1], ranges[j][1])
                        }; 
                        ranges[j] = null;
                    }
                }
            }
            ranges = Arrays.stream(ranges).filter(r -> r != null).toArray(long[][]::new);
        } while (lastLen > ranges.length);
        IO.println(Arrays.stream(ranges).mapToLong(r -> 1+r[1]-r[0]).sum());
    }
}
