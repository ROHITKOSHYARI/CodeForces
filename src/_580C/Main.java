package _580C;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static int answer;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = sc.nextInt();
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int[] arr = new int[n+1];
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i = 0 ;i <= n ; i++){
            list.add(new ArrayList<>());
        }
        for(int i = 0 ;i < n-1 ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            list.get(u).add(v);
            list.get(v).add(u);
        }
        answer = 0;
        dfs(list, arr ,1, -1, 0, c);
        System.out.println(answer);
    }
    public static void dfs(ArrayList<ArrayList<Integer>> list ,int[] cats, int node, int parent, int consecutive, int m){
        if(cats[node] == 1){
            consecutive++;
        }
        else{
            consecutive = 0;
        }
        if(consecutive > m){
            return;
        }
        boolean isLeaf = true;
        for(int child : list.get(node)){
            if(child == parent){
                continue;
            }
            isLeaf = false;
            dfs(list, cats, child, node, consecutive, m);
        }
        if(isLeaf){
            answer++;
        }
    }
}
