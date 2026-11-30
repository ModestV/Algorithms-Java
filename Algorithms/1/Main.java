import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws IOException {
        runTests();

        int[] sizes = {1000, 2000, 4000, 8000, 16000};
        int repeats = 5;
        Random random = new Random(42);

        try (PrintWriter csv = new PrintWriter("results.csv")) {
            csv.println("type,n,bubble_ms,quick_ms");

            for (String type : new String[]{"random", "reversed"}) {
                for (int n : sizes) {
                    int[] original = new int[n];
                    for (int i = 0; i < n; i++) {
                        original[i] = type.equals("random")
                                ? random.nextInt(10000)
                                : n - i;
                    }

                    int[] expected = original.clone();
                    Arrays.sort(expected);

                    long bubbleTotal = 0;
                    long quickTotal = 0;

                    for (int repeat = 0; repeat < repeats; repeat++) {
                        int[] bubble = original.clone();
                        int[] quick = original.clone();

                        long start = System.nanoTime();
                        bubbleSort(bubble);
                        bubbleTotal += System.nanoTime() - start;

                        start = System.nanoTime();
                        quickSort(quick, 0, quick.length - 1);
                        quickTotal += System.nanoTime() - start;

                        if (!Arrays.equals(bubble, expected)
                                || !Arrays.equals(quick, expected)) {
                            throw new AssertionError("Ошибка сортировки");
                        }
                    }

                    double bubbleMs = bubbleTotal / (repeats * 1_000_000.0);
                    double quickMs = quickTotal / (repeats * 1_000_000.0);
                    csv.printf(Locale.US, "%s,%d,%.6f,%.6f%n",
                            type, n, bubbleMs, quickMs);
                }
            }
        }

        System.out.println("Результаты сохранены в results.csv");
    }

    private static void bubbleSort(int[] a) {
        for (int end = a.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    private static void quickSort(int[] a, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivot = a[left + (right - left) / 2];
        int i = left;
        int j = right;

        while (i <= j) {
            while (a[i] < pivot) {
                i++;
            }
            while (a[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            }
        }

        quickSort(a, left, j);
        quickSort(a, i, right);
    }

    private static void runTests() {
        int[][] examples = {
            {}, {1}, {2, 1}, {1, 2, 3}, {3, 2, 1}, {3, -2, 0, -2}
        };

        for (int[] original : examples) {
            int[] expected = original.clone();
            Arrays.sort(expected);

            int[] bubble = original.clone();
            bubbleSort(bubble);

            int[] quick = original.clone();
            quickSort(quick, 0, quick.length - 1);

            if (!Arrays.equals(bubble, expected)
                    || !Arrays.equals(quick, expected)) {
                throw new AssertionError("Тест не пройден: "
                        + Arrays.toString(original));
            }
        }

        System.out.println("Все тесты пройдены");
    }
}