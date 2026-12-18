package _279B;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int t = sc.nextInt();
        int[] book = new int[b];
        for (int i = 0; i < b; i++) {
            book[i] = sc.nextInt();
        }
        int sum = 0;
        int max_size = 0;
        int i = 0;
        int j = 0;
        while(j < b){
            sum += book[j];
            if(sum > t){
                sum-= book[i];
                i++;
            }
            max_size = Math.max(max_size, j-i+1);
            j++;
        }
        System.out.println(max_size);
    }
}
