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
      for (int j=0; j<mat[i].length; i++) {
        if ((i&1) == (j&1)) s += mat[i][j];
      }
    }
    return s;
  } 
}
