package _339D;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[1 << n];
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }
        SegementTree st = new SegementTree(arr);
        boolean userOr = (n % 2 == 1);
        st.build(0,0,arr.length-1,userOr);
        for(int j = 0 ; j < m ; j++){
            int p = sc.nextInt() - 1;
            int b = sc.nextInt();
            st.update(0,0,arr.length-1,p,b,userOr);
            System.out.println(st.getNode());
        }
    }
    static class SegementTree{
        int[] tree;
        int[] arr;
        int n;
        SegementTree(int[] arr){
            this.arr = arr;
            this.n = arr.length;
            this.tree = new int[4*n];
        }
        public void build(int node, int start, int end, boolean useOr){
            if(start == end){
                tree[node] = arr[start];
                return;
            }
            int mid = (end - start) / 2 + start;
            build(2*node + 1, start, mid, !useOr);
            build(2*node + 2, mid + 1, end, !useOr);
            if (useOr)
                tree[node] = tree[2 * node + 1] | tree[2 * node + 2];
            else
                tree[node] = tree[2 * node + 1] ^ tree[2 * node + 2];
        }
        public int getNode(){
            return tree[0];
        }
        public void update(int node, int start, int end, int index, int value, boolean useOr){
            if(start == end){
                arr[index] = value;
                tree[node] = value;
                return;
            }
            int mid = ( end - start ) / 2 + start;
            if(index <= mid){
                update(2*node + 1, start, mid, index, value, !useOr);
            }
            else{
                update(2*node + 2, mid+1, end, index, value, !useOr);
            }
            if (useOr)
                tree[node] = tree[2 * node + 1] | tree[2 * node + 2];
            else
                tree[node] = tree[2 * node + 1] ^ tree[2 * node + 2];
        }
    }
}
