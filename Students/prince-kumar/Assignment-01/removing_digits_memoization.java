import java.util.*;

class removing_digits_memoization {

    static int[] dp;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        System.out.println(solve(n));
        sc.close();
    }

    static int solve(int n) {
        if (n == 0) return 0;

        if (dp[n] != Integer.MAX_VALUE) {
            return dp[n];
        }

        int x = n;

        while (x > 0) {
            int d = x % 10;
            x /= 10;

            if (d != 0) {
                dp[n] = Math.min(dp[n], 1 + solve(n - d));
            }
        }

        return dp[n];
    }
}