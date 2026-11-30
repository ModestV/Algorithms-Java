import java.util.Scanner;

public class Task_4_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Программа вычисляет площадь треугольника по основанию и высоте.");
        System.out.print("Введите длину основания и высоту через пробел: ");

        if (!input.hasNextDouble()) {
            System.out.println("Ошибка: основание должно быть числом.");
            return;
        }
        double base = input.nextDouble();

        if (!input.hasNextDouble()) {
            System.out.println("Ошибка: высота должна быть числом.");
            return;
        }
        double height = input.nextDouble();

        if (!Double.isFinite(base) || !Double.isFinite(height) || base <= 0 || height <= 0) {
            System.out.println("Ошибка: основание и высота должны быть конечными положительными числами.");
            return;
        }

        double area = base >= height ? (base / 2) * height : base * (height / 2);
        if (!Double.isFinite(area) || area == 0) {
            System.out.println("Ошибка: площадь выходит за пределы представимого диапазона.");
            return;
        }
        System.out.println("Площадь треугольника: " + area);
    }
}
