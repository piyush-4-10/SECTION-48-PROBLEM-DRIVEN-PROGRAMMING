// CSES - Dice Combinations (Greedy) -- NOT A VALID SOLUTION, shown only for comparison.
//
// Choice rule tried: "always throw the largest face (6) that still fits, then use the
// remainder". This builds exactly ONE sequence of throws.
//
// Why greedy fails: the problem asks for the NUMBER of ordered ways to reach n, not for
// one way or an optimum. A greedy rule commits to a single path, so it can never count
// the others. Example: n = 3 has 4 ways (1+1+1, 1+2, 2+1, 3) but greedy finds only 1;
// n = 4 has 8 ways and greedy again finds 1. Counting problems need DP
// (see dice_combinations_memoization / dice_combinations_tabulation for the real answer).
//
// This program prints the greedy count next to the correct DP count so the failure is
// visible. Do not treat the greedy line as the answer.
import java.util.*;

public class dice_combinations_greedy {
    static final int MOD = 1_000_000_007;

    // Greedy: take the biggest face each time. It always yields one sequence.
    static int greedyCount(int n) {
        int remaining = n;
        while (remaining > 0) {
            remaining -= Math.min(6, remaining);
        }
        return 1;
    }

    // Reference DP, used only to show the correct value.
    static int correctCount(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int s = 1; s <= n; s++) {
            long total = 0;
            for (int face = 1; face <= 6 && face <= s; face++) total += dp[s - face];
            dp[s] = (int) (total % MOD);
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Greedy result (INVALID): " + greedyCount(n));
        System.out.println("Correct answer (DP)    : " + correctCount(n));
    }
}
