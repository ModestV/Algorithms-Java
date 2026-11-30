import java.util.Scanner;

public class Lab2Task2 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double x = input.nextDouble();
            int n = input.nextInt();

            if (!(Math.abs(x) < 1) || n <= 0) {
                System.out.println("Ошибка: требуется |x| < 1 и N > 0.");
                return;
            }

            double numerator = x;
            double sum = x;
            double factor = -x * x;
            for (long k = 1; k <= n; k++) {
                numerator *= factor;
                sum += numerator / (2 * k + 1);
            }
            System.out.println(sum);
        }
    }
}
