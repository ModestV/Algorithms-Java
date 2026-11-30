import java.util.Locale;

public class Lab2Task1 {
    public static void main(String[] args) {
        for (int degrees = 0; degrees <= 90; degrees += 5) {
            double cosine = Math.cos(Math.toRadians(degrees));
            System.out.printf(Locale.ROOT, "cos(%d°) = %.6f%n", degrees, cosine);
        }
    }
}
