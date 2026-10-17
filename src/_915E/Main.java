package _915E;

import java.io.*;
import java.util.*;

public class Main {

    static long[] tree;
    static int[] lazy;
    static long[] x;

    // Build initially: everything is working
    static void build(int node, int l, int r) {
        if (l == r) {
            tree[node] = x[l + 1] - x[l];
            return;
        }

        int mid = (l + r) / 2;

        build(node * 2, l, mid);
        build(node * 2 + 1, mid + 1, r);

        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }

    // Set entire segment to 0 or 1
    static void apply(int node, int l, int r, int value) {
        if (value == 1) {
            tree[node] = x[r + 1] - x[l];
        } else {
            tree[node] = 0;
        }

        lazy[node] = value;
    }

    static void push(int node, int l, int r) {
        if (lazy[node] == -1 || l == r)
            return;

        int mid = (l + r) / 2;

        apply(node * 2, l, mid, lazy[node]);
        apply(node * 2 + 1, mid + 1, r, lazy[node]);

        lazy[node] = -1;
    }

    static void update(int node, int l, int r,
                       int ql, int qr, int value) {

        if (ql <= l && r <= qr) {
            apply(node, l, r, value);
            return;
        }

        push(node, l, r);

        int mid = (l + r) / 2;

        if (ql <= mid) {
            update(node * 2, l, mid, ql, qr, value);
        }

        if (qr > mid) {
            update(node * 2 + 1, mid + 1, r, ql, qr, value);
        }

        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }

    // Fast input because Scanner is too slow for 3e5 operations
    static class FastScanner {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;

                if (len <= 0)
                    return -1;
            }

            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c;

            do {
                c = read();
            } while (c <= ' ');

            long num = 0;

            while (c > ' ') {
                num = num * 10 + (c - '0');
                c = read();
            }

            return num;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }

    public static void main(String[] args) throws Exception {

        FastScanner fs = new FastScanner();

        int n = fs.nextInt();
        int q = fs.nextInt();

        long[] L = new long[q];
        long[] R = new long[q];
        int[] K = new int[q];

        // At most 2 coordinates per query
        long[] coords = new long[2 * q + 2];

        int count = 0;

        // Keep the original queries
        for (int i = 0; i < q; i++) {
            L[i] = fs.nextLong();
            R[i] = fs.nextLong();
            K[i] = fs.nextInt();

            coords[count++] = L[i];
            coords[count++] = R[i] + 1;
        }

        // Also include boundaries
        coords[count++] = 1;
        coords[count++] = (long) n + 1;

        // Sort
        Arrays.sort(coords, 0, count);

        // Remove duplicates
        x = new long[count];
        int m = 0;

        for (int i = 0; i < count; i++) {
            if (m == 0 || coords[i] != x[m - 1]) {
                x[m++] = coords[i];
            }
        }

        // Number of elementary segments
        int segments = m - 1;

        tree = new long[4 * segments];
        lazy = new int[4 * segments];

        Arrays.fill(lazy, -1);

        // Initially every day is working
        build(1, 0, segments - 1);

        StringBuilder out = new StringBuilder();

        for (int i = 0; i < q; i++) {

            // Find the coordinate positions
            int left = Arrays.binarySearch(x, 0, m, L[i]);
            int right = Arrays.binarySearch(x, 0, m, R[i] + 1) - 1;

            // k = 1 -> non-working -> 0
            // k = 2 -> working     -> 1
            int value = (K[i] == 1) ? 0 : 1;

            update(1, 0, segments - 1,
                    left, right, value);

            out.append(tree[1]).append('\n');
        }

        System.out.print(out);
    }
}