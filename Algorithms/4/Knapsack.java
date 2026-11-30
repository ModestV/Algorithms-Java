import java.math.BigInteger;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Scanner;
import java.util.StringJoiner;

public class Knapsack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int capacity = input.nextInt();

        BigInteger[] dp = new BigInteger[capacity + 1];
        Arrays.fill(dp, BigInteger.ZERO);
        BitSet[] took = new BitSet[n];
        int[] weights = new int[n];
        BigInteger limit = BigInteger.valueOf(capacity);

        for (int item = 0; item < n; item++) {
            BigInteger inputWeight = input.nextBigInteger();
            BigInteger value = input.nextBigInteger();
            took[item] = new BitSet();
            if (inputWeight.compareTo(limit) > 0) {
                continue;
            }
            int weight = inputWeight.intValueExact();
            weights[item] = weight;
            for (int available = capacity; available >= weight; available--) {
                BigInteger withItem = dp[available - weight].add(value);
                if (withItem.compareTo(dp[available]) > 0) {
                    dp[available] = withItem;
                    took[item].set(available);
                }
            }
        }

        int[] selected = new int[n];
        int count = 0;
        int remaining = capacity;
        for (int item = n - 1; item >= 0; item--) {
            if (took[item].get(remaining)) {
                selected[count++] = item;
                remaining -= weights[item];
            }
        }

        StringJoiner indices = new StringJoiner(" ");
        for (int i = count - 1; i >= 0; i--) {
            indices.add(Integer.toString(selected[i]));
        }
        System.out.println(dp[capacity]);
        System.out.println(indices);
    }
}