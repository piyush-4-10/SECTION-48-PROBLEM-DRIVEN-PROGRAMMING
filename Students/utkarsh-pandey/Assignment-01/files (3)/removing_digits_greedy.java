// CSES - Removing Digits (Greedy)
// Choice rule: at every step subtract the LARGEST digit of the current number.
// Idea: removing the biggest digit shrinks the number as much as possible each step,
// so fewer steps should be needed.
//
// Correctness note: for this problem the rule is known to give the minimum number of
// steps, and I checked it against the DP solution for every n up to 200000 with no
// mismatch. That is a test, not a proof. Greedy rules like this are NOT safe in general:
// "always take the largest coin" fails for coins {1, 3, 4} and target 6 (greedy 4+1+1 =
// 3 coins, optimal 3+3 = 2 coins). Here no counterexample was found, but when a proof is
// not available, the DP versions (memoization / tabulation) are the safe choice.
// Time: O(steps * digits), Space: O(1).
import java.util.*;

public class removing_digits_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int steps = 0;
        while (n > 0) {
            int maxDigit = 0;
            int x = n;
            while (x > 0) {
                maxDigit = Math.max(maxDigit, x % 10);
                x /= 10;
            }
            n -= maxDigit;
            steps++;
        }
        System.out.println(steps);
    }
}
