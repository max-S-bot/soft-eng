import java.math.BigInteger; 
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import static java.util.Arrays.*;

public class Day10 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day10.txt");
    public static void main(String[] args) throws java.io.IOException {
        Machine[] data = Files.lines(path).map(m -> new Machine(m.substring(1, m.indexOf("]")).toCharArray(), stream(m.substring(m.indexOf("("), m.lastIndexOf(")")+1).split(" ")).map(b -> stream(b.substring(1, b.length()-1).split(",")).mapToInt(Integer::parseInt).toArray()).toArray(int[][]::new), stream(m.substring(m.indexOf("{")+1, m.indexOf("}")).split(",")).mapToInt(Integer::parseInt).toArray())).toArray(Machine[]::new);
        long total1 = 0, total2 = 0;
        boolean flag1, flag2; 
        for (Machine m : data) {
            flag2 = (flag1 = true);
            for (int n=1; flag1 || flag2; n++) {
                for (int[] perm : permute(n, m.buttons().length)) {
                    int[] lights = new int[m.target().length];
                    for (int p : perm)
                        click(lights, m.buttons()[p]);
                    if (flag1 && equalLights(m.target(), lights)) {
                        total1 += n;
                        flag1 = false;
                    }
                    // flag2 = false; //uncomment to run only part 1
                    if (flag2 && Arrays.equals(lights, m.joltage())) {
                        total2 += n;
                        flag2 = false;
                    }
                    if (!flag1 && !flag2) break;
                }
            }
        }
        IO.println(total1);
        IO.println(total2);
    }

    private static boolean equalLights(char[] target, int[] lights) {
        assert lights.length == target.length: "length mismatch";
        for (int i=0; i<lights.length; i++)
            if (lights[i]%2 != target[i]%2) 
                return false;
        return true;
    }

    private static final Map<int[], int[][]> cache = new HashMap<>(); 
    
    private static int[][] permute(int... args) {
        int n = args[0], c = args[1];
        if (cache.containsKey(args)) 
            return cache.get(args);
        int[][] perms = new int[choose(n+c-1, n)][n];
        int[] cur = new int[n];
        for (int i=0; i<perms.length; i++) {
            perms[i] = cur;
            cur = Arrays.copyOf(cur, n);
            for (int k=0; k<n; k++)
                if (cur[k] < c-1) {
                    cur[k]++;
                    for (int t=0; t<k; t++)
                        cur[t] = cur[k];
                    break;
                }
        }
        cache.put(args, perms);
        return perms;
    }

    private static int choose(int c, int n) {
        assert c >= n: "choose error";
        return fact(BigInteger.valueOf(c)).divide(fact(BigInteger.valueOf(c-n)).multiply(fact(BigInteger.valueOf(n)))).intValueExact();
    }

    private static BigInteger fact(BigInteger n) {
        return n.equals(BigInteger.ZERO) ? BigInteger.ONE :
        fact(n.subtract(BigInteger.ONE)).multiply(n); 
    }

    private static void click(int[] lights, int[] button) {
        for (int n : button)
            lights[n]++;
    }
}

record Machine(char[] target, int[][] buttons, int[] joltage) {
    @Override
    public String toString() {
        return "{"+Arrays.toString(target)+", "+deepToString(buttons)+", "+Arrays.toString(joltage)+"}";
    }
}
