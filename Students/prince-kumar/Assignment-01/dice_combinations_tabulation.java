import java.util.*;

class dice_combinations_tabulation {

    static final long MOD = 1000000007;

    static long count(int n) {
        long[] dp = new long[n + 1];
        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            long sum = 0;

            for (int j = 1; j <= 6 && j <= i; j++) {
                sum = (sum + dp[i - j]) % MOD;
            }

            dp[i] = sum;
        }

        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(count(n));

        sc.close();
    }
}