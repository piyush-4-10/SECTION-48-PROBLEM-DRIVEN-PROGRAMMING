import java.util.*;

class dice_combinations_memoization {

    static long[] dp;
    static long mod = 1000000007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new long[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fun(n));
        sc.close();
    }

    static long fun(int n) {
        if (n == 0) return 1;

        if (dp[n] != -1) return dp[n];

        long ans = 0;

        for (int i = 1; i <= 6; i++) {
            if (n >= i) {
                ans = (ans + fun(n - i)) % mod;
            }
        }

        return dp[n] = ans;
    }
}