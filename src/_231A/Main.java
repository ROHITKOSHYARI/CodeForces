package _231A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][3];
        for(int i = 0 ; i < n ; i++){
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
            arr[i][2] = sc.nextInt();
        }
        int count = 0;
        for(int[] nums : arr){
            int c1 = 0;
            for(int i : nums){
                if(i == 1){
                    c1++;
                }
            }
            if(c1 >= 2){
                count++;
            }
        }
        System.out.println(count);
    }
}
