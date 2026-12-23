package _545C;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if( n == 1){
            System.out.println(1);
            return;
        }
        long[] x = new long[n];
        long[] h = new long[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextLong();
            h[i] = sc.nextLong();
        }
        boolean left;
        boolean right;



        int count = 2;
        for(int i = 1 ; i < n-1 ; i++){
            left = x[i] - h[i] > x[i-1];
            right = x[i] + h[i] < x[i+1];
            if(left) count++;
            else if (right) {
                count++;
                x[i] = x[i] + h[i];
            }
        }
        System.out.println(count);
    }
}