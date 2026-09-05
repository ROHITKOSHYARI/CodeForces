package _915E;

import java.util.Scanner;

public class Main {

    static class Node {

        long l, r;
        long sum;

        Node left, right;

        // -1 = mixed
        //  0 = holiday
        //  1 = working
        int lazy = 1;

        Node(long l, long r) {
            this.l = l;
            this.r = r;

            // Initially all days are working
            sum = r - l + 1;
        }

        void push() {

            if (l == r)
                return;

            long mid = (l + r) / 2;

            if (left == null) {
                left = new Node(l, mid);
                right = new Node(mid + 1, r);
            }

            if (lazy != -1) {

                left.lazy = lazy;
                right.lazy = lazy;

                if (lazy == 1) {
                    left.sum = left.r - left.l + 1;
                    right.sum = right.r - right.l + 1;
                } else {
                    left.sum = 0;
                    right.sum = 0;
                }

                lazy = -1;
            }
        }

        void update(long ql, long qr, int k) {

            // No overlap
            if (qr < l || r < ql)
                return;

            // Completely inside
            if (ql <= l && r <= qr) {

                if (k == 1) {
                    // Holiday
                    sum = 0;
                    lazy = 0;
                } else {
                    // Working
                    sum = r - l + 1;
                    lazy = 1;
                }

                return;
            }

            push();

            left.update(ql, qr, k);
            right.update(ql, qr, k);

            sum = left.sum + right.sum;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        int q = sc.nextInt();

        Node root = new Node(1, n);

        while (q-- > 0) {

            long l = sc.nextLong();
            long r = sc.nextLong();
            int k = sc.nextInt();

            root.update(l, r, k);

            System.out.println(root.sum);
        }

        sc.close();
    }
}