// CSES - Removing Digits (Memoization / top-down DP)
// f(x) = minimum steps to reach 0 from x: f(0) = 0 and
// f(x) = 1 + min(f(x - d)) over the nonzero digits d of x. Results are cached in memo[].
// The recursion can be very deep, so it runs in a thread with a large stack.
// Time: O(n * digits), Space: O(n).
import java.util.*;

public class removing_digits_memoization {
    static int[] memo;

    static int f(int x) {
        if (x == 0) return 0;
        if (memo[x] != -1) return memo[x];
        int best = Integer.MAX_VALUE;
        int y = x;
        while (y > 0) {
            int d = y % 10;
            if (d != 0) best = Math.min(best, f(x - d));
            y /= 10;
        }
        memo[x] = best + 1;
        return memo[x];
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        Thread t = new Thread(null, () -> System.out.println(f(n)), "dp", 1L << 29);
        t.start();
        t.join();
    }
}
