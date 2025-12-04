import java.nio.file.Files;
import java.nio.file.Path;

public class Day1 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day1.txt");
    public static void main(String[] args) throws java.io.IOException {
        int[] arrData = Files.lines(path).mapToInt(t -> 
        (t.charAt(0)=='L'?-1:1) * Integer.parseInt(t.substring(1))).toArray();
        int d = 50;
        long c = 0;
        for (int t : arrData) 
            if ((d = (100+(d+t)%100)%100) == 0)
                c++;
        IO.println(c);
        d = 50;
        c = 0;
        for (int t : arrData) {
            c += Math.abs(((d=d+t)>0 || d-t==0 ? 0 : -1) + d/100); 
            d = (100+(d%100))%100;
        }
        IO.println(c);
    }
}
