// CSES - Dice Combinations (Tabulation / bottom-up DP)
// dp[s] = number of ordered ways to reach sum s using dice throws (faces 1..6).
// dp[0] = 1 and dp[s] = dp[s-1] + dp[s-2] + ... + dp[s-6] (only terms with s-face >= 0).
// The answer is printed modulo 10^9 + 7.
// Time: O(6n), Space: O(n).
import java.util.*;

public class dice_combinations_tabulation {
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int s = 1; s <= n; s++) {
            long total = 0;
            for (int face = 1; face <= 6; face++) {
                if (s - face >= 0) total += dp[s - face];
            }
            dp[s] = (int) (total % MOD);
        }
        System.out.println(dp[n]);
    }
}
