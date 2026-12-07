// CSES - Dice Combinations (Memoization / top-down DP)
// f(s) = number of ways to build sum s: f(0) = 1, f(s) = sum of f(s - face) for face 1..6,
// and f(s) = 0 for s < 0. Every state is computed once and cached in memo[].
// Recursion can go about n levels deep, so the work runs in a thread with a large stack.
// Time: O(6n), Space: O(n).
import java.util.*;

public class dice_combinations_memoization {
    static final int MOD = 1_000_000_007;
    static int[] memo;

    static int f(int s) {
        if (s < 0) return 0;
        if (s == 0) return 1;
        if (memo[s] != -1) return memo[s];
        long total = 0;
        for (int face = 1; face <= 6; face++) {
            total += f(s - face);
        }
        memo[s] = (int) (total % MOD);
        return memo[s];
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
