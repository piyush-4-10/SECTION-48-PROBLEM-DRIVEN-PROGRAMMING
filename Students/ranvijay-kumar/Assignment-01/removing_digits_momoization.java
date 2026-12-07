
import java.util.*;

public class Main {

    static int solve(int n, int[] dp) {

        if(n == 0) return 0;

        if(dp[n] != -1) {
            return dp[n];
        }

        int temp = n;
        int ans = Integer.MAX_VALUE;

        while(temp > 0) {

            int digit = temp % 10;
            temp = temp / 10;

            if(digit != 0) {

                ans = Math.min(ans, 1 + solve(n-digit, dp));
            }
        }

        return dp[n] = ans;
    }

    public static void main(String[] args) {

        int n = 27;

        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        System.out.println(solve(n, dp));
    }
}
