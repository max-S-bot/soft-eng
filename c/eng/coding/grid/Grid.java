import static java.util.Arrays.*;

public class Grid {
  public int sumRow(int[][] mat, int r) {
    return stream(mat[r]).sum();
  }
}
