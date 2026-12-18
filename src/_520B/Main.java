package _520B;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int count = 0;

        while (m > n) {
            if (m % 2 == 0) {
                m /= 2;
            } else {
                m++;
            }
            count++;
        }

        count += n - m;

        System.out.println(count);
        sc.close();
    }
}
