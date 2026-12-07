import java.util.*;

class dice_combinations_greedy {
    static final long MOD = 1000000007L;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        sc.close();

        if (n < 0) {
            return;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            long ways = 0;
            for (int dice = 1; dice <= 6 && dice <= i; dice++) {
                ways = (ways + dp[i - dice]) % MOD;
            }
            dp[i] = ways;
        }

        System.out.print(dp[n]);
    }
}
