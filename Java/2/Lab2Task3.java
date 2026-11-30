import java.util.Scanner;

public class Lab2Task3 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            long number = input.nextLong();
            while (number > 0) {
                if (number % 10 == 2) {
                    System.out.println("True");
                    return;
                }
                number /= 10;
            }
            System.out.println("False");
        }
    }
}
