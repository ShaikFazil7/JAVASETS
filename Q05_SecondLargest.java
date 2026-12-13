public class Q05_SecondLargest {
    public static void main(String[] args) {
        int[][] tests = {{10, 20, 5, 8, 30}, {5, 5, 4, 3}, {12, 45, 23, 67, 34}};
        for (int t = 0; t < tests.length; t++) {
            int[] a = tests[t];
            int first = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;
            for (int i = 0; i < a.length; i++) {
                if (a[i] > first) {
                    second = first;
                    first = a[i];
                } else if (a[i] > second && a[i] != first) {
                    second = a[i];
                }
            }
            System.out.println("Test " + (t + 1) + " -> " + second);
        }
    }
}
