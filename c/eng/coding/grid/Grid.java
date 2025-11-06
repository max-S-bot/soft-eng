import static java.util.Arrays.stream;
import static java.util.Arrays.asList;
import static java.util.stream.Stream.iterate;
import static java.util.stream.IntStream.range;
import static java.util.Collections.reverse;

public class Grid {
  
  public int sumRow(int[][] mat, int r) {
    return stream(mat[r]).sum();
  }

  public int sumColumn(int[][] mat, int c) {
    return stream(mat).mapToInt(r -> r[c]).sum();
  }

  public int sumGrid(int[][] mat) {
    return stream(mat).mapToInt(r -> stream(r).sum()).sum();
  }

  public boolean inBounds(int[][] mat, int r, int c) {
    return r>=0 && c>=0 && r<mat.length && c<mat[0].length;
  }

  public int sumNeighbors(int[][] mat, int r, int c) {
    return stream(new int[][] {
      {r-1, c}, {r-1, c+1}, {r-1, c-1},
      {r+1, c}, {r+1, c+1}, {r+1, c-1},
      {r, c-1}, {r, c+1}
    }).filter(p -> inBounds(mat, p[0], p[1]))
    .mapToInt(p -> mat[p[0]][p[1]]).sum();
  }

  public int sumCheckerboard(int[][] mat) {
    return range(0, mat.length).mapToInt(i -> iterate(0, j -> j+1)
    .limit(mat[i].length).filter(j -> (i&1) == (j&1))
    .mapToInt(j -> mat[i][j]).sum()).sum();
  } 

  // STREAMS!!!!!!
  public String collectZigZag(String[][] mat) {
    /*String str = "";
    for (int i=0; i<mat.length; i++) {
      var ev = (i&1) == 0;
      int l = mat[i].length;
      int s = ev ? 0 : l-1;
      int d = ev ? 1 : -1;
      for (int j=s; ev?j<l:j>=0; j+=d) {
        str += mat[i][j];
      }
    }
    return str;*/
    return iterate(0, i -> i+1).limit(mat.length)
    .map(i -> {
      if ((i&1)==1) reverse(asList(mat[i]));
      return stream(mat[i]).reduce("", (a,s) -> a+s);
    }).reduce("", (a,s) -> a+s);
  } 

  // sometimes doesn't work when tBnd == dBnd
  // and when lBnd == rBnd
  // testcases got changed? twice?
  public String collectSpiral(String[][] mat) {
    System.err.println(stream(mat).map(r->asList(r)+"\n").toList());
    String str = "";
    int lBnd = 0;
    int rBnd = mat[0].length-1;
    int tBnd = 0;
    int dBnd = mat.length-1;
    int i = 0, j = 0;
    int n = (rBnd+1) * (dBnd+1);
    for (int c=0; c<n; c++) {
      str += mat[i][j];
      if (lBnd == rBnd) {
        System.err.println(lBnd+", "+i+", "+j);
        // this will do stuff
        //i--;
        //continue;
      }
      if (tBnd == dBnd) {
        System.err.println(tBnd+", "+i+", "+j);
        // as will this
        //j--;
        //continue;
      }
      if (i==tBnd && j<rBnd) {
        j++;
        if (j==rBnd) tBnd++;
      } else if (j==rBnd && i<dBnd) {
        i++;
        if (i==dBnd) rBnd--;
      } else if (i==dBnd && j>lBnd) {
        j--;
        if (j==lBnd) dBnd--;
      } else {
        i--;
        if (i==tBnd) lBnd++;
      }
    }
    return str;
  }
}
