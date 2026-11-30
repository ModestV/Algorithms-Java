import java.util.Scanner;

public class Lab3Task2 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int n = input.nextInt();
            boolean[] seen = new boolean[n + 1];
            for (int position = 1; position <= n; position++) {
                int value = input.nextInt();
                if (value < 1 || value > n || seen[value]) {
                    System.out.println(position);
                    return;
                }
                seen[value] = true;
            }
            System.out.println(0);
        }
    }
}
