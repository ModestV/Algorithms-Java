import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class MinCoins {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int target = input.nextInt();

        int unreachable = target + 1;
        int[] dp = new int[target + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;

        BigInteger limit = BigInteger.valueOf(target);
        for (int i = 0; i < n; i++) {
            BigInteger denomination = input.nextBigInteger();
            if (denomination.compareTo(limit) > 0) {
                continue;
            }
            int coin = denomination.intValueExact();
            for (int sum = coin; sum <= target; sum++) {
                dp[sum] = Math.min(dp[sum], dp[sum - coin] + 1);
            }
        }

        System.out.println(dp[target] == unreachable ? -1 : dp[target]);
    }
}
