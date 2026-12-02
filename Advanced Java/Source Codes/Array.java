import java.util.Arrays;

public class Array {

  public static void main(String[] args) {
    char[] arr = new char[] { 97, 98, 99, 100, 101, 102, 103, 104, 105 };

    for (int i = 0; i < arr.length; i++) {
      System.out.println(arr[i]);
    }

    int[][] matrix = new int[][] { { 1, 2 }, { 4, 5, 6 }, { 7, 8, 9 } };
    System.out.println(Arrays.deepToString(matrix));
    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[i].length; j++) {
        System.out.println(matrix[i][j]);
      }
    }

    int[][][] _3d = new int[][][] { { { 1, 2 } } };
    System.out.println(_3d[0][0][1]);
  }
}
