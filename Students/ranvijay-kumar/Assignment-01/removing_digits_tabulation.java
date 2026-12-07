
public class Main {

    public static void main(String[] args) {

        int n = 27;

        int[] dp = new int[n+1];

        dp[0] = 0;

        for(int i = 1; i <= n; i++) {

            dp[i] = Integer.MAX_VALUE;

            int temp = i;

            while(temp > 0) {

                int digit = temp % 10;
                temp = temp / 10;

                if(digit != 0) {

                    dp[i] = Math.min(dp[i],
                                     1 + dp[i-digit]);
                }
            }
        }

        System.out.println(dp[n]);
    }
}
