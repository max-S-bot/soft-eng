import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day5 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day5.txt");
    public static void main(String[] args) throws java.io.IOException {
        var rangesAndIngredients = Files.readString(path).split("\n\n");
        var ranges = Arrays.stream(rangesAndIngredients[0]
        .split("\n")).map(rng -> Arrays.stream(rng.split("-"))
        .mapToLong(s -> Long.valueOf(s)).toArray()).toArray(long[][]::new);
        var rngs = ranges;
        long fresh = Arrays.stream(rangesAndIngredients[1]
        .split("\n")).mapToLong(Long::parseLong).filter(ing -> Arrays.stream(rngs)
        .filter(rng -> ing>=rng[0] && ing<=rng[1]).count()>0).count();
        IO.println(fresh);
        int lastLen;
        do {
            lastLen = ranges.length;
            for (int i=0; i<ranges.length; i++)
                for (int j=i+1; j<ranges.length && ranges[i] != null; j++)
                    if (ranges[j] != null && 
                    ((ranges[j][0] <= ranges[i][0] && 
                    ranges[i][0] <= ranges[j][1]) || 
                    (ranges[j][1] >= ranges[i][1] && 
                    ranges[i][1] >= ranges[j][0]) ||
                    (ranges[i][0] <= ranges[j][0] && 
                    ranges[j][0] <= ranges[i][1]) ||
                    (ranges[i][1] >= ranges[j][1] && 
                    ranges[j][1] >= ranges[i][0]))) {
                        ranges[i] = new long[] {
                            Math.min(ranges[i][0], ranges[j][0]),
                            Math.max(ranges[i][1], ranges[j][1])
                        }; 
                        ranges[j] = null;
                    }
            ranges = Arrays.stream(ranges).filter(r -> r != null).toArray(long[][]::new);
        } while (lastLen > ranges.length);
        long posFresh = Arrays.stream(ranges).mapToLong(r -> 1+r[1]-r[0]).sum();
        IO.println(posFresh);
    }
}