package _71A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String[] arr = new String[n];
        for(int i = 0 ; i < n ; i ++){
            arr[i] = sc.nextLine();
        }
        for(int i = 0 ; i < n ; i ++){
            String s = arr[i];
            int l = s.length();
            if(l>10){
                String sn = "" + s.charAt(0) + (l - 2) + s.charAt(l - 1);
                arr[i] = sn;
            }
        }
        for(int i = 0 ; i < n ; i ++){
            System.out.println(arr[i]);
        }
    }
}
