import java.util.*;

class dice_combinations_greedy {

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
        if (n < 0) return 0;

        if (n == 0 || n == 1) return dp[n] = 1;

        if (dp[n] != -1) return dp[n];

        dp[n] = (fun(n - 1) + fun(n - 2) + fun(n - 3)
               + fun(n - 4) + fun(n - 5) + fun(n - 6)) % mod;

        return dp[n];
    }
}