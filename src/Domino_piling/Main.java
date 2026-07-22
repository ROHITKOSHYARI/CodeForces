package Domino_piling;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int area = m*n;
        int domino = 2;
        System.out.println(area / domino);
    }
}
