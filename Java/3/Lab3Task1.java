import java.util.Scanner;
import java.util.StringJoiner;

public class Lab3Task1 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] numbers = new int[input.nextInt()];
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = input.nextInt();
            }

            int count = 0;
            StringJoiner evenNumbers = new StringJoiner(" ");
            for (int i = numbers.length - 1; i >= 0; i--) {
                if (numbers[i] % 2 == 0) {
                    evenNumbers.add(Integer.toString(numbers[i]));
                    count++;
                }
            }
            System.out.println(evenNumbers);
            System.out.println(count);
        }
    }
}
