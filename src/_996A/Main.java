package _996A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] cash = {100, 20, 10, 5, 1};
        int count = 0;
        for(int note : cash){
            count += n/note;
            n%=note;
        }

        System.out.println(count);
    }
}
