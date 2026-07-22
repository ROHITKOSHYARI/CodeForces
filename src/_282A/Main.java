package _282A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String[] arr = new String[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextLine();
        }
        int x = 0;
        for(String s : arr){
            if(s.equals("X++")){
                x++;
            }
            else if(s.equals("++X")){
                ++x;
            }
            else if(s.equals("--X")){
                --x;
            }
            else{
                x--;
            }
        }
        System.out.println(x);
    }
}
