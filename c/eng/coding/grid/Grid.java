import static java.util.Arrays.*;

public class Grid {
  
  public int sumRow(int[][] mat, int r) {
    return stream(mat[r]).sum();
  }

  public int sumColumn(int[][] mat, int c) {
    int s = 0;
    for (int i=0; i<mat.length; i++) {
      s += mat[i][c];
    }
    return s;
    
  }

  public int sumGrid(int[][] mat) {
    return stream(mat).mapToInt(r -> stream(r).sum()).sum();
  }

  public boolean inBounds(int[][] mat, int r, int c) {
    return r>=0 && c>=0 && r<mat.length && c<mat[0].length;
  }

  public int sumNeighbors(int[][] mat, int r, int c) {
    int[][] pos = {
      {r-1, c}, {r-1, c+1}, {r-1, c-1},
      {r+1, c}, {r+1, c+1}, {r+1, c-1},
      {r, c-1}, {r, c+1}
    };
    return stream(pos).filter(p -> inBounds(mat, p[0], p[1]))
    .mapToInt(p -> mat[p[0]][p[1]]).sum();
  }

  public int sumCheckerboard(int[][] mat) {
    int s = 0;
    for (int i=0; i<mat.length; i++) {
      for (int j=0; j<mat[i].length; j++) {
        if ((i&1) == (j&1)) s += mat[i][j];
      }
    }
    return s;
  } 

  public String collectZigZag(String[][] mat) {
    String str = "";
    for (int i=0; i<mat.length; i++) {
      var ev = (i&1) == 0;
      int l = mat[i].length;
      int s = ev ? 0 : l-1;
      int d = ev ? 1 : -1;
      for (int j=s; ev?j<l:j>=0; j+=d) {
        str += mat[i][j];
      }
    }
    return str;
  } 

  // sometimes doesn't work when tBnd == dBnd
  // and when lBnd == rBnd
  public String collectSpiral(String[][] mat) {
    String str = "";
    int lBnd = 0;
    int rBnd = mat[0].length-1;
    int tBnd = 0;
    int dBnd = mat.length-1;
    int i = 0, j = 0;
    int n = (rBnd+1) * (dBnd+1);
    for (int c=0; c<n; c++) {
      str += mat[i][j];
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
