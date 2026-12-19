package _455A;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[100001];
        int max = 0;
        for(int i = 0 ;i < n ; i++){
            int x  = sc.nextInt();
            arr[x] += x;
            max = Math.max(max, x);
        }
        long[] dp = new long[100001];
        Arrays.fill(dp, -1);
        System.out.println(answer(arr, max+1, 0, dp));
    }
    public static long answer(long[] arr, int n, int i, long[] dp){
        if(i >= n){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        long skip = answer(arr, n, i+1, dp );
        long take = arr[i] + answer( arr, n, i+2, dp);
        return dp[i] = Math.max(skip, take);
    }
}
