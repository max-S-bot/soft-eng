import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day12 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day12.txt");
    public static void main(String[] args) throws java.io.IOException {
        IO.println(Arrays.stream(Arrays.asList(Files.readString(path).split("\n\n")).getLast().split("\n")).map(r -> Arrays.stream(r.split("x|:\s|\s")).mapToInt(Integer::parseInt).toArray()).mapToInt(r -> Arrays.stream(Arrays.copyOfRange(r, 2, r.length)).sum() <= (r[0]/3)*(r[1]/3) ? 1 : 0).sum());
    }
}
