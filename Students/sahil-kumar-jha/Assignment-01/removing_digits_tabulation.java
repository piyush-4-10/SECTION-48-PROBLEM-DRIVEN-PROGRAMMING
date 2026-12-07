// CSES - Removing Digits (Tabulation / bottom-up DP)
// dp[i] = minimum steps to reduce i to 0, where each step subtracts one digit of the
// current number. dp[0] = 0 and dp[i] = 1 + min(dp[i - d]) over the nonzero digits d of i.
// Time: O(n * digits), Space: O(n).
import java.util.*;

public class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int best = Integer.MAX_VALUE;
            int x = i;
            while (x > 0) {
                int d = x % 10;
                if (d != 0) best = Math.min(best, dp[i - d]);
                x /= 10;
            }
            dp[i] = best + 1;
        }
        System.out.println(dp[n]);
    }
}
