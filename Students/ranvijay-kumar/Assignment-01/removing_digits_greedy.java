
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int count = 0;

        while(n > 0) {

            int temp = n;
            int maxDigit = 0;

            while(temp > 0) {

                int digit = temp % 10;

                maxDigit = Math.max(maxDigit, digit);

                temp = temp / 10;
            }

            n = n - maxDigit;

            count++;
        }

        System.out.println(count);
    }
}
