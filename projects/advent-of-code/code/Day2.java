import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    static final String PATH = "projects/advent-of-code/data/";
    public static void main(String[] args) throws java.io.IOException {
        long[][] arrData = java.util.Arrays.stream(Files.lines(Path.of(PATH+"day2.txt"))
        .reduce("", (a, c) -> a+c).split(",")).map(rng -> java.util.Arrays.stream(rng.split("-"))
        .mapToLong(s -> Long.parseLong(s)).toArray()).toArray(long[][]::new);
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
                for (int j=1; j<=l/2; j++) {
                    if (l%j != 0) continue;
                    var strs = new String[l/j];
                    java.util.Arrays.fill(strs, s.substring(0, j));
                    if (s.equals(String.join("", strs))) {
                        newSum += i;
                        break;
                    }
                }
            }
        IO.println(newSum);
    }
}
