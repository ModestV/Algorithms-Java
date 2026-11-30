import java.util.Scanner;

public class Lab2TriangleMenu {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                printMenu();
                if (!input.hasNextLine()) {
                    return;
                }

                switch (input.nextLine().trim()) {
                    case "1":
                        if (!runCalculation(input)) {
                            return;
                        }
                        break;
                    case "2":
                        showProgramInfo();
                        break;
                    case "3":
                        showDeveloperInfo();
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Ошибка: выберите 0, 1, 2 или 3.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("0. Выход");
        System.out.print("Выберите пункт: ");
    }

    private static void showProgramInfo() {
        System.out.println("Программа вычисляет площадь треугольника по основанию и высоте.");
        System.out.println("Формула: S = основание × высота / 2.");
    }

    private static void showDeveloperInfo() {
        System.out.println("Разработчик: Владислав Половинка, студент УрФУ.");
    }

    private static boolean runCalculation(Scanner input) {
        while (true) {
            System.out.print("Введите основание и высоту через пробел или «выход»: ");
            if (!input.hasNextLine()) {
                return false;
            }
            String line = input.nextLine().trim();
            if (line.equalsIgnoreCase("выход")) {
                return false;
            }

            try (Scanner values = new Scanner(line)) {
                double base = readPositive(values);
                double height = readPositive(values);
                if (values.hasNext() || Double.isNaN(base) || Double.isNaN(height)) {
                    System.out.println("Ошибка: введите два конечных положительных числа.");
                    continue;
                }

                double area = triangleArea(base, height);
                if (!Double.isFinite(area) || area == 0) {
                    System.out.println("Ошибка: площадь выходит за пределы диапазона double.");
                    continue;
                }
                System.out.println("Площадь треугольника: " + area);
                return true;
            }
        }
    }

    private static double readPositive(Scanner input) {
        if (!input.hasNextDouble()) {
            return Double.NaN;
        }
        double value = input.nextDouble();
        return Double.isFinite(value) && value > 0 ? value : Double.NaN;
    }

    private static double triangleArea(double base, double height) {
        return base >= height ? (base / 2) * height : base * (height / 2);
    }
}
