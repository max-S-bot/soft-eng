import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Day2 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day2.txt");
    public static void main(String[] args) throws java.io.IOException {
        long[][] arrData = Arrays.stream(Files.readString(path)
        .split(",")).map(rng -> Arrays.stream(rng.split("-"))
        .mapToLong(s -> Long.valueOf(s)).toArray()).toArray(long[][]::new);
        long sum = 0, newSum = 0;
        for (var rng : arrData) 
            for (long i=rng[0]; i<=rng[1]; i++) {
                var s = String.valueOf(i);
                var l = s.length();
                for (int j=1; j<=l/2; j++)
                    if (s.substring(0, j).repeat(l/j).equals(s)) {
                        newSum += i;
                        break;
                    }
                if (s.substring(0, l/2).equals(s.substring(l/2)))
                    sum += i;
            }
        IO.println(sum);
        IO.println(newSum);
    }
}