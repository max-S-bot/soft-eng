import java.nio.file.Files; 
import java.nio.file.Path;

public class Day7 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day7.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path).filter(s -> 
            s.indexOf("^") + s.indexOf("S") > -2) // for efficiency
            .map(StringBuilder::new).toArray(StringBuilder[]::new);
        int sIdx = data[0].indexOf("S");
        data[0].replace(sIdx, sIdx+1, "|");
        long splits = 0;
        var tLines = new java.util.HashMap<Integer, Long>(); // the hashmap reigns supreme!!!!
        tLines.put(sIdx, 1L); 
        for (int i=1; i<data.length; i++)
            for (int j=0; j<data[i].length(); j++)
                if (data[i-1].charAt(j) == '|')
                    if (data[i].charAt(j) == '.')
                        data[i].replace(j, j+1, "|");
                    else if (data[i].charAt(j) == '^') {
                        long n = tLines.remove(j);
                        tLines.put(j-1, n+tLines.getOrDefault(j-1, 0L));
                        tLines.put(j+1, n+tLines.getOrDefault(j+1, 0L));
                        data[i].replace(j-1, j+2, "|^|");
                        splits++;
                    }
        IO.println(splits);
        long timelines = tLines.values().stream().reduce(Long::sum).get();
        IO.println(timelines);
    }
}