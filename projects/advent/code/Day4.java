import java.nio.file.Files; 
import java.nio.file.Path;

public class Day4 {
    static final Path path = Path.of("/workspaces/max-S-bot/projects/advent/data/day4.txt");
    public static void main(String[] args) throws java.io.IOException {
        var arrData = Files.lines(path).map(r -> r.toCharArray()).toArray(char[][]::new);
        boolean doingP1 = true;
        long c = 0, lastC;
        final int m = arrData.length;
        final int k =  arrData[0].length;
        do {
            lastC = c;
            java.util.List<int[]> toReplace = new java.util.ArrayList<>();
            for (int i=0; i<m; i++)
                for (int j=0; j<k; j++) {
                    if (arrData[i][j] == '.') continue;
                    if(java.util.Arrays.stream(new int[][] {
                        {i+1, j+1}, {i+1, j}, {i+1, j-1},
                        {i-1, j+1}, {i-1, j}, {i-1, j-1},
                        {i, j-1}, {i, j+1}
                    }).filter(p -> p[0]>=0 && p[0]<m && p[1]>=0 && p[1]<k)
                    .filter(p -> arrData[p[0]][p[1]] == '@').count()<4) {
                        c++;
                        toReplace.add(new int[] {i, j});
                    }
                }
            for (var p : toReplace)
                arrData[p[0]][p[1]] = '.';
            if (doingP1 && ((doingP1 = false) || true))
                IO.println(c);
        } while(lastC < c);
        IO.println(c);
    }
}