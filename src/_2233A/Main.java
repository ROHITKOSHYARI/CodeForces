package _2233A;

import java.util.Scanner;

public class Main {

    static long ceilDiv(long a, long b) {
        return (a + b - 1) / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long x = sc.nextLong();
            long y = sc.nextLong();
            long z = sc.nextLong();

            // Option 1: no AI
            long withoutAI = ceilDiv(n, x + y);

            // Option 2: use AI
            long withAI;

            long finishDuringSetup = ceilDiv(n, x);

            if (finishDuringSetup <= z) {
                withAI = finishDuringSetup;
            } else {
                long remaining = n - z * x;
                withAI = z + ceilDiv(remaining, x + 10 * y);
            }

            System.out.println(Math.min(withoutAI, withAI));
        }
    }
}