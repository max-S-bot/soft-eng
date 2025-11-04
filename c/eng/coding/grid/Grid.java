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
}
