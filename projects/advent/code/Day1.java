import java.nio.file.Files;
import java.nio.file.Path;

public class Day1 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day1.txt");
    public static void main(String[] args) throws java.io.IOException {
        int[] arrData = Files.lines(path).mapToInt(t -> 
        (t.charAt(0)=='L'?-1:1) * Integer.parseInt(t.substring(1))).toArray();
        long c1 = 0, c2 = 0;
        int d = 50;
        for (int t : arrData) {
            c2 += Math.abs(((d=d+t)>0 || d-t==0 ? 0 : -1) + d/100); 
            if ((d = (100+(d%100))%100) == 0) c1++;
        }
        IO.println(c1);
        IO.println(c2);
    }
}