import java.util.Scanner;
import java.util.StringJoiner;

public class Lab3Task4 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int rows = input.nextInt();
            int cols = input.nextInt();
            int[][] matrix = new int[rows][cols];
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    matrix[row][col] = input.nextInt();
                }
            }

            StringJoiner output = new StringJoiner(" ");
            for (int col = 0; col < cols; col++) {
                for (int offset = 0; offset < rows; offset++) {
                    int row = col % 2 == 0 ? offset : rows - 1 - offset;
                    output.add(Integer.toString(matrix[row][col]));
                }
            }
            System.out.println(output);
        }
    }
}
