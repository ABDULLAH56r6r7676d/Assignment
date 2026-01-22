class RecursionProblems {

    static int factorial(int n) {
        if (n == 1) return 1;
        return n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static int sum(int[] a, int i) {
        if (i == a.length) return 0;
        return a[i] + sum(a, i + 1);
    }

    static boolean isSorted(int[] a, int i) {
        if (i == a.length - 1) return true;
        if (a[i] > a[i + 1]) return false;
        return isSorted(a, i + 1);
    }

    static int min(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.min(a[i], min(a, i + 1));
    }

    static int max(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.max(a[i], max(a, i + 1));
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};

        System.out.println(factorial(5));
        System.out.println(fibonacci(6));
        System.out.println(sum(arr, 0));
        System.out.println(isSorted(new int[]{3,5,7,9},0));
        System.out.println(min(arr,0));
        System.out.println(max(arr,0));
    }
}

