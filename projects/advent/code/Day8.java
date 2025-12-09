import static java.lang.Math.*; 
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day8 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day8.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path).map(p -> (List<Long>) Arrays
        .stream(p.split(",")).map(Long::parseLong).toList()).toList();
        var allCombos = new ArrayList<List<List<Long>>>() {{
            for (int i=0; i<data.size(); i++)
                for (int j=i+1; j<data.size(); j++)
                    add(List.of(data.get(i), data.get(j)));
        }};
        Collections.sort(allCombos, (c1, c2) -> {
            return (int) java.util.stream.Stream.of(c1, c2).mapToDouble(c ->
            sqrt(java.util.stream.IntStream.range(0, 3).mapToDouble(
            k -> pow(c.get(0).get(k)-c.get(1).get(k), 2)).sum()))
            .reduce((x, y) -> x - y).getAsDouble();
        });
        var circuits = new HashSet<Set<List<Long>>>();
        var usedBoxes = new HashSet<List<Long>>();
        List<List<Long>> last = null;
        for (int n=0; n<allCombos.size(); n++) {
            List<List<Long>> minCombo = allCombos.get(n);
            if (circuits.size() == 1 
            && usedBoxes.size() == data.size()) break;
            if (usedBoxes.containsAll(minCombo)) {
                Set<List<Long>> c0 = null;
                Set<List<Long>> c1 = null;
                for (var c : circuits) {
                    if (c.contains(minCombo.get(0))) 
                        c0 = c;
                    if (c.contains(minCombo.get(1))) 
                        c1 = c;
                }
                assert c1 != null && c0 != null;
                if (c1 != c0) {
                    c1.addAll(c0);
                    c0.clear();
                    last = minCombo;
                }
            } 
            if (usedBoxes.contains(minCombo.get(0)) 
            != usedBoxes.contains(minCombo.get(1)))
                out: for (var b : minCombo)
                    if (usedBoxes.contains(b))
                        for (var c : circuits)
                            if (c.contains(b)) {
                                c.addAll(minCombo);
                                break out;
                            }
            if (!usedBoxes.containsAll(minCombo)) last = minCombo;
            if (!usedBoxes.contains(minCombo.get(1)) 
            && !usedBoxes.contains(minCombo.get(0)))
                circuits.add(new HashSet<>(minCombo));
            usedBoxes.addAll(minCombo); 
            if (n == 999) {
                long max1 = 0;
                long max2 = 0;
                long max3 = 0;
                for (var c : circuits)
                    if (c.size() > max1) {
                        max3 = max2;
                        max2 = max1;
                        max1 = c.size();
                    } else if (c.size() > max2) {
                        max3 = max2;
                        max2 = c.size();
                    } else if (c.size() > max3) {
                        max3 = c.size();
                    }
                IO.println(max1*max2*max3);
            } 
        }
        assert last != null;
        IO.println(last.get(0).get(0)*last.get(1).get(0));
    }
}