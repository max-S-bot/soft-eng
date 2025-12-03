import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Day2 {
    static final String PATH = "projects/advent-of-code/data/";
    public static void main(String[] args) throws java.io.IOException {
        long[][] arrData = Arrays.stream(Files.lines(Path.of(PATH+"day2.txt"))
        .reduce("", (a, c) -> a+c).split(",")).map(rng -> Arrays.stream(rng.split("-"))
        .mapToLong(s -> Long.valueOf(s)).toArray()).toArray(long[][]::new);
        long sum = 0;
        for (var rng : arrData) 
            for (long i=rng[0]; i<=rng[1]; i++) {
                var s = String.valueOf(i);
                if (s.substring(0, s.length()/2).equals(s.substring(s.length()/2)))
                    sum += i;
            }
        IO.println(sum);
        long newSum = 0;
        for (var rng : arrData) 
            for (long i=rng[0]; i<=rng[1]; i++) {
                var s = String.valueOf(i);
                var l = s.length();
                for (int j=1; j<=l/2; j++)
                    if (s.substring(0, j).repeat(l/j).equals(s)) {
                        newSum += i;
                        break;
                    }
            }
        IO.println(newSum);
    }
}