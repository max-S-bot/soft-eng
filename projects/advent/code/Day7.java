import java.nio.file.Files; 
import java.nio.file.Path;

public class Day7 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day7.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data = Files.lines(path).filter(s -> s.indexOf("^")+s.indexOf("S")!=-2)
        .map(StringBuilder::new).toList();
        int sIdx = data.get(0).indexOf("S");
        data.get(0).replace(sIdx, sIdx+1, "|");
        long splits = 0;
        var tLines = new java.util.HashMap<Integer, Long>();
        tLines.put(sIdx, 1L); 
        for (int i=1; i<data.size(); i++)
            for (int j=0; j<data.get(i).length(); j++)
                if (data.get(i-1).charAt(j) == '|')
                    if (data.get(i).charAt(j) == '.')
                        data.get(i).replace(j, j+1, "|");
                    else if (data.get(i).charAt(j) == '^') {
                        long n = tLines.remove(j);
                        tLines.put(j-1, n+tLines.getOrDefault(j-1, 0L));
                        tLines.put(j+1, n+tLines.getOrDefault(j+1, 0L));
                        data.get(i).replace(j-1, j+2, "|^|");
                        splits++;
                    }
        IO.println(splits);
        long timelines = tLines.values().stream().reduce(0L, (a, c) -> a+c);
        IO.println(timelines);
    }
}