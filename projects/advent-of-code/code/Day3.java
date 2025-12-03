import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day3 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent-of-code/data/day3.txt");
    public static void main(String[] args) throws java.io.IOException {
        var p1 = Files.lines(path).mapToInt(b -> {
            int t = Arrays.stream(b.substring(0, b.length()-1).split(""))
            .mapToInt(Integer::parseInt).max().getAsInt();
            int o = Arrays.stream(b.substring(b.indexOf(""+t)+1).split(""))
            .mapToInt(Integer::parseInt).max().getAsInt();
            return 10*t+o;
        }).sum();
        IO.println(p1);
        var p2 = Files.lines(path).mapToLong(b -> {
            int prevN = -1;
            int prevI = 0;
            long tot = 0;
            for (int i=11; i>=0; i--) {
                tot += (long) Math.pow(10, i) * (prevN = 
                Arrays.stream((b.substring(prevI = b.indexOf(""+prevN, prevI)+1, b.length()-i))
                .split("")).mapToInt(Integer::parseInt).max().getAsInt());
            }
            return tot;
        }).sum();
        IO.println(p2);
    }

}
