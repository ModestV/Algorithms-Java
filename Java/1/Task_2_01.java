import java.util.Scanner;

public class Task_2_01 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите x: ");
            if (!input.hasNextDouble()) {
                System.out.println("Ошибка: x должен быть числом.");
                return;
            }

            double x = input.nextDouble();
            double xSquared = x * x;
            double y = 3 * xSquared * xSquared * xSquared - 6 * xSquared - 5;
            System.out.println("y = " + y);
        }
    }
}
