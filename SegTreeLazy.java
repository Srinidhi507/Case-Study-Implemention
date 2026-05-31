import java.util.Arrays;

class SegTreeLazy {

    long[] tree, lazy;

    SegTreeLazy(int n) {
        tree = new long[4 * n];
        lazy = new long[4 * n];
    }

    // Build Segment Tree
    void build(int node, int lo, int hi, long[] a) {

        if (lo == hi) {
            tree[node] = a[lo];
            return;
        }

        int m = (lo + hi) / 2;

        build(node * 2, lo, m, a);
        build(node * 2 + 1, m + 1, hi, a);

        tree[node] = Math.max(
                tree[node * 2],
                tree[node * 2 + 1]
        );
    }

    // Push Lazy Updates
    public void pushDown(int node) {

        if (lazy[node] == 0)
            return;

        for (int c = node * 2;
             c <= node * 2 + 1;
             c++) {

            tree[c] += lazy[node];
            lazy[c] += lazy[node];
        }

        lazy[node] = 0;
    }

    // Range Update
    void updateRange(int node,
                     int lo,
                     int hi,
                     int l,
                     int r,
                     long d) {

        // No overlap
        if (r < lo || l > hi)
            return;

        // Complete overlap
        if (l <= lo && hi <= r) {

            tree[node] += d;
            lazy[node] += d;
            return;
        }

        // Partial overlap
        pushDown(node);

        int m = (lo + hi) / 2;

        updateRange(node * 2,
                lo, m,
                l, r, d);

        updateRange(node * 2 + 1,
                m + 1, hi,
                l, r, d);

        tree[node] = Math.max(
                tree[node * 2],
                tree[node * 2 + 1]
        );
    }

    // Range Maximum Query
    long queryMax(int node,
                  int lo,
                  int hi,
                  int l,
                  int r) {

        // No overlap
        if (r < lo || l > hi)
            return Long.MIN_VALUE;

        // Complete overlap
        if (l <= lo && hi <= r)
            return tree[node];

        // Partial overlap
        pushDown(node);

        int m = (lo + hi) / 2;

        return Math.max(
                queryMax(node * 2,
                        lo, m,
                        l, r),

                queryMax(node * 2 + 1,
                        m + 1, hi,
                        l, r)
        );
    }

    // Main Method
    public static void main(String[] args) {

        int n = 16;

        // Initial values = 3
        long[] arr = new long[n];
        Arrays.fill(arr, 3);

        SegTreeLazy st =
                new SegTreeLazy(n);

        st.build(1, 0, n - 1, arr);

        // update [3,9] += 5
        st.updateRange(
                1, 0, n - 1,
                3, 9, 5
        );

        // update [7,14] += 2
        st.updateRange(
                1, 0, n - 1,
                7, 14, 2
        );

        // query max [0,15]
        System.out.println(
                "Max in [0,15] = "
                        + st.queryMax(
                        1, 0, n - 1,
                        0, 15
                )
        );

        // update [0,4] += 6
        st.updateRange(
                1, 0, n - 1,
                0, 4, 6
        );

        // query max [5,12]
        System.out.println(
                "Max in [5,12] = "
                        + st.queryMax(
                        1, 0, n - 1,
                        5, 12
                )
        );
    }
}
