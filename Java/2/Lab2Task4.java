import java.util.Scanner;

public class Lab2Task4 {
    public static double perimeter(double x1, double y1, double x2, double y2) {
        double width = Math.abs(x2 - x1);
        double height = Math.abs(y2 - y1);
        return 2 * (width + height);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double x1 = input.nextDouble();
            double y1 = input.nextDouble();
            double x2 = input.nextDouble();
            double y2 = input.nextDouble();
            System.out.println(perimeter(x1, y1, x2, y2));
        }
    }
}
