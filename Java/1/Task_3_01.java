import java.util.Scanner;

public class Task_3_01 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите три целых числа: ");
            int positive = 0;
            int negative = 0;

            for (int i = 0; i < 3; i++) {
                if (!input.hasNextInt()) {
                    System.out.println("Ошибка: нужно ввести три целых числа.");
                    return;
                }

                int number = input.nextInt();
                if (number > 0) {
                    positive++;
                } else if (number < 0) {
                    negative++;
                }
            }

            System.out.println("Положительных: " + positive);
            System.out.println("Отрицательных: " + negative);
        }
    }
}
