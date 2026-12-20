package _1201C;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        if(n == 1){
            System.out.println(arr[0] + k);
            return;
        }
        Arrays.sort(arr);
        int meianidx = n/2;
        int median = arr[meianidx];
        int i = n/2 + 1;
        while(i<n){
            long count = i-meianidx;
            long diff = arr[i] - median;
            long cost = count*diff;
            if(k>=cost){
                k -= cost;
                median = arr[i];
                i++;
            }
            else{
                break;
            }
        }
        median += k/(i-meianidx);
        System.out.println(median);
    }
}
