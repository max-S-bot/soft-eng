import java.nio.file.Files; 
import java.nio.file.Path;
import java.util.Arrays;

public class Day6 {
    // used the find and replace thing to remove 
    // extra white space in original input for day6_1.txt
    static final Path path1 = Path.of("/workspaces/max-S-bot/projects/advent/data/day6_1.txt");
    static final Path path2 = Path.of("/workspaces/max-S-bot/projects/advent/data/day6_2.txt");
    public static void main(String[] args) throws java.io.IOException {
        var data1 = Files.lines(path1).map(r -> r.split(" ")).toArray(String[][]::new);
        int m = data1.length;
        int k = data1[0].length;
        long sum = 0;
        for (int j=0; j<k; j++) {
            char op = data1[m-1][j].charAt(0);
            long total = op == '+' ? 0 : 1;
            for (int i=0; i<m-1; i++) {
                int num = Integer.parseInt(data1[i][j]);
                total = op == '+' ? total+num : total*num;
            }
            sum += total;
        }
        IO.println(sum);
        sum = 0;
        var data2 =  Files.lines(path2).map(String::toCharArray).toArray(char[][]::new);
        String ops = new String(data2[m-1]);
        for (int j=0; j<k-1; j++) {
            int opIdx = nthIndexOfOp(ops, j+1);
            int l = nthIndexOfOp(ops, j+2) - opIdx - 1;
            sum += sumCol(data2, opIdx, m, l);
        }
        int opIdx = nthIndexOfOp(ops, k);
        sum += sumCol(data2, opIdx, m, ops.length()-opIdx);
        IO.println(sum);
        
    }

    private static long sumCol (char[][] data2, int opIdx, int m, int l) {
        long[] nums = new long[l];
        for (int i=0; i<m-1; i++)
            for (int n=0; n<l; n++) {
                if (data2[i][opIdx+n] == ' ')
                    continue;
                nums[n] *= 10;
                nums[n] += data2[i][opIdx+n] - '0';
            }
        char op = data2[m-1][opIdx];
        return Arrays.stream(nums).reduce(op=='+'?0:1, (a, c) -> op=='+'?a+c:a*c);
    }

    private static int nthIndexOfOp(String str, int n) {
        int idx = 0;
        for (int i=1; i<n; i++) {
            int iP = str.indexOf('+', idx+1);
            int iM = str.indexOf('*', idx+1);
            if (iP == -1 && iM == -1) return -1;
            else if (iP == -1) idx = iM;
            else if (iM == -1) idx = iP;
            else idx = Math.min(iP, iM);
            
        }
        return idx;
    }
}