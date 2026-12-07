import java.util.*;

class removing_digits_greedy {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt = 0;

        while (n > 0) {
            n -= fun(n);
            cnt++;
        }

        System.out.println(cnt);
        sc.close();
    }

    static int fun(int n) {
        int max = 0;

        while (n > 0) {
            int d = n % 10;
            max = Math.max(max, d);
            n /= 10;
        }

        return max;
    }
}