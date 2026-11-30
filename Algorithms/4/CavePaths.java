import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CavePaths {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer dimensions = new StringTokenizer(input.readLine());
        int rows = Integer.parseInt(dimensions.nextToken());
        int cols = Integer.parseInt(dimensions.nextToken());

        long[] paths = new long[cols];
        paths[0] = 1;
        for (int row = 0; row < rows; row++) {
            String cells = input.readLine();
            for (int col = 0; col < cols; col++) {
                if (cells.charAt(col) == '#') {
                    paths[col] = 0;
                } else if (col > 0) {
                    long fromLeft = paths[col - 1];
                    if (paths[col] > Long.MAX_VALUE - fromLeft) {
                        paths[col] = Long.MAX_VALUE;
                    } else {
                        paths[col] += fromLeft;
                    }
                }
            }
        }

        System.out.println(paths[cols - 1]);
    }
}
