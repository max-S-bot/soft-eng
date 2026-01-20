import java.math.BigInteger; 
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import static java.util.Arrays.*;

public class Day10 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day10.txt");
    public static void main(String[] args) throws java.io.IOException {
        Machine[] data = Files.lines(path).map(m -> new Machine(m.substring(1, m.indexOf("]")).toCharArray(), stream(m.substring(m.indexOf("("), m.lastIndexOf(")")+1).split(" ")).map(b -> stream(b.substring(1, b.length()-1).split(",")).mapToInt(Integer::parseInt).toArray()).toArray(int[][]::new), stream(m.substring(m.indexOf("{")+1, m.indexOf("}")).split(",")).mapToInt(Integer::parseInt).toArray())).toArray(Machine[]::new);
        /*var answers = new HashMap<Integer, Integer>();
        int d = 0;
        //doMachine(data[d], d, answers);
        IO.println(answers);
        IO.println(LA.solveEq(stream(data[d].buttons()).mapToInt(b -> b.length).toArray(), stream(data[d].joltage()).sum(), data[d]));
        System.exit(0);
        Arrays.stream("2,5,6,8,9,10,11,14,15,16,17,18,19,21,22,26,27,28,32,33,36,37,40,41,42,43,44,45,46,47,48,50,53,54,55,56,58,60,61,63,65,66,67,69,70,73,74,76,78,79,80,81,82,83,84,85,86,88,92,94,95,97,99,100,102,104,105,106,107,108,111,112,116,117,118,119,120,121,123,124,126,127,130,131,133,134,135,136,137,138,141,142,143,144,145,146,147,149,150,151,152,153,154,155,156,157,158,159,160,162,163,164,166".split(","))
        .mapToInt(Integer::parseInt).parallel().forEach(mc -> {
            answers.put(mc, LA.solveEq(stream(data[mc].buttons()).mapToInt(b -> b.length).toArray(), stream(data[mc].joltage()).sum(), data[mc]).stream().mapToInt(x -> x).min().getAsInt());
        });
        IO.println(answers.keySet().stream().mapToInt(x -> x).sum());
        */
        long total = 0;
        for (Machine m : data) {
            int[][] patterns = java.util.stream.IntStream
            .range(0, 1<<m.buttons().length).mapToObj(i -> {
                var stuff = new int[m.joltage().length];
                for (int j=0; j<m.buttons().length; j++) {
                    if(((i>>j) & 1) == 1)
                        click(stuff, m.buttons()[j]);
                }
                return stuff;
            }).toArray(int[][]::new);
            //IO.println(deepToString(patterns));
            total += reddit(m, patterns);
        }
        IO.println(total);
        IO.println(part1(data));
    }

    private static int reddit(Machine m, int[][] patterns) {
        if (stream(m.joltage()).sum() == 0) {
            //IO.println(deepToString(patterns));
            IO.println("machine complete");
            return 0;
        }
        if (stream(m.joltage()).filter(j -> j%2 == 0).count() != 0) {
            setAll(m.joltage(), j -> m.joltage()[j]/2);
            return 2*reddit(m, patterns);
        }
        if (stream(m.joltage()).filter(j -> j < 0).count() != 0) {
            IO.println(Arrays.toString(m.joltage()));
            IO.println(m);
            IO.println("something's wrong");
            System.exit(-1);
        }
        IO.println("test");
        var temp = stream(patterns).filter(p -> equalLights(m.joltage(), p)).toArray(int[][]::new);
        int[] temptemp = null;
        IO.println(deepToString(temp));
        int min = 9999999;
        for (int[] l : temp) {
            int s = stream(l).sum();
            if (s < min) {
                min = s;
                temptemp = l;
            }
        }
        var lights = temptemp;
        if (lights == null) {
            IO.println("somethings wrong");
            IO.println(deepToString(patterns));
            IO.println(m);
            System.exit(-1);
        }
        setAll(m.joltage(), j -> (m.joltage()[j]-lights[j])/2);
        return 2 + 2*reddit(m, patterns);
        /*for (int n=1; ; n++) {
                int c = m.buttons().length;
                int N = choose(n+c-1, n);
                int[] cur = new int[n];
                for (int i=0; i<N; i++) {
                    int[] lights = new int[m.joltage().length];
                    for (int p : cur)
                        click(lights, m.buttons()[p]);
                    if (equalLights(m.joltage(), lights)) {
                        // important stuff going on here 
                        setAll(m.joltage(), j -> (m.joltage()[j]-lights[j])/2);
                        //cache.put(pat, new Reddit(lights, n));
                        return n + 2*reddit(m, patterns);
                    }
                    for (int k=0; k<n; k++)
                        if (cur[k] < c-1) {
                            cur[k]++;
                            for (int t=0; t<k; t++)
                                cur[t] = cur[k];
                            break;
                        }
                }
        }
        //return Collections.min(pos);*/
    }

    private static void doMachine(Machine m, int mc, Map<Integer, Integer> answers) {
        IO.println("starting machine "+mc);
        int[] lens = stream(m.buttons()).mapToInt(b -> b.length).toArray();
        int totalJoltage = stream(m.joltage()).sum();
        out: for (int n=1; ; n++) {
            IO.println(n);
            assert n <= totalJoltage: "maxClicks exceeded";
            int c = m.buttons().length;
            int N = choose(n+c-1, n);
            int[] cur = new int[n];
            for (int i=0; i<N; i++) {
                int[] lights = new int[m.target().length];
                if (stream(cur).map(p -> lens[p]).sum() == totalJoltage) {
                    for (int p : cur) {
                        if (tooFat(lights, m.joltage())) {
                            break;
                        }
                        click(lights, m.buttons()[p]);
                    }
                    if (Arrays.equals(lights, m.joltage())) {
                        answers.put(mc, n);
                        break out;
                    }
                }
                for (int k=0; k<n; k++)
                    if (cur[k] < c-1) {
                        cur[k]++;
                        for (int t=0; t<k; t++)
                            cur[t] = cur[k];
                        break;
                    }
            }
        }
        IO.println("machine "+mc+" complete: "+answers.get(mc));
}


    // returns true if any element of lights
    // is greater thans it's corresponding element
    // in joltage
    public static boolean tooFat(int[] lights, int[] joltage) {
        assert lights.length == joltage.length;
        for (int i=0; i<lights.length; i++)
            if (lights[i] > joltage[i]) 
                return true;
        return false;
    }

    private static long part1(Machine[] data) {
        long total = 0;
        for (Machine m : data) {
            out: for (int n=1; ; n++) {
                int c = m.buttons().length;
                int N = choose(n+c-1, n);
                int[] cur = new int[n];
                for (int i=0; i<N; i++) {
                    int[] lights = new int[m.target().length];
                    for (int p : cur)
                        click(lights, m.buttons()[p]);
                    if (equalLights(m.target(), lights)) {
                        total += n;
                        break out;
                    }
                    for (int k=0; k<n; k++)
                        if (cur[k] < c-1) {
                            cur[k]++;
                            for (int t=0; t<k; t++)
                                cur[t] = cur[k];
                            break;
                        }
                }
            }
        }
        return total;
    }

    private static boolean equalLights(int[] target, int[] lights) {
        assert lights.length == target.length: "length mismatch";
        for (int i=0; i<lights.length; i++)
            if (lights[i]%2 != target[i]%2) 
                return false;
        return true;
    }

    private static boolean equalLights(char[] target, int[] lights) {
        assert lights.length == target.length: "length mismatch";
        for (int i=0; i<lights.length; i++)
            if (lights[i]%2 != target[i]%2) 
                return false;
        return true;
    }

    private static int choose(int c, int n) {
        return fact(BigInteger.valueOf(c))
            .divide(fact(BigInteger.valueOf(c-n))
                .multiply(fact(BigInteger.valueOf(n))))
            .intValueExact();
    }

    private static BigInteger fact(BigInteger n) {
        return n.equals(BigInteger.ZERO) ? BigInteger.ONE :
        fact(n.subtract(BigInteger.ONE)).multiply(n); 
    }

    public static void click(int[] lights, int[] button) {
        for (int n : button)
            lights[n]++;
    }
}

record Machine(char[] target, int[][] buttons, int[] joltage) {
    public String toString() {
        return deepToString(buttons) + ", " + Arrays.toString(joltage);
    }
}
record Reddit(int[] lights, int n) {
    public String toString() {
        return Arrays.toString(lights)+" "+n;
    }
}
