class Searching {

    static int binaryIter(int[] a, int x) {
        int l = 0, r = a.length - 1;
        while (l <= r) {
            int m = (l + r) / 2;
            if (a[m] == x) return m;
            if (a[m] < x) l = m + 1;
            else r = m - 1;
        }
        return -1;
    }

    static int binaryRec(int[] a, int l, int r, int x) {
        if (l > r) return -1;
        int m = (l + r) / 2;
        if (a[m] == x) return m;
        if (a[m] > x) return binaryRec(a, l, m - 1, x);
        return binaryRec(a, m + 1, r, x);
    }

    static int linearRec(int[] a, int i, int x) {
        if (i == a.length) return -1;
        if (a[i] == x) return i;
        return linearRec(a, i + 1, x);
    }

    static int minRec(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.min(a[i], minRec(a, i + 1));
    }

    static int maxRec(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.max(a[i], maxRec(a, i + 1));
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        System.out.println(binaryIter(arr, 20));
        System.out.println(binaryRec(arr, 0, arr.length - 1, 25));
        System.out.println(linearRec(arr, 0, 12));

        System.out.println("Min: " + minRec(arr, 0));
        System.out.println("Max: " + maxRec(arr, 0));
    }
}
