package _1324D;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i = 0 ;i < n ; i ++){
            a[i] = sc.nextInt();
        }
        for(int i = 0 ;i < n ; i ++){
            b[i] = sc.nextInt();
        }
        int[] c = new int[n];
        for(int i = 0 ; i < n ; i ++){
            c[i] = a[i] - b[i];
        }
        Arrays.sort(c);
        int left = 0;
        int right = n-1;
        long count = 0;
        while(left < right){
            if(c[left]+c[right]>0){
                count += right-left;
                right--;
            }
            else{
                left++;
            }
        }
        System.out.println(count);
    }
}
