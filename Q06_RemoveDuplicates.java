public class Q06_RemoveDuplicates {
    public static void main(String[] args) {
        int[][] tests = {{1, 2, 2, 3, 4, 4, 5}, {5, 5, 5, 5}, {1, 2, 3, 4}};
        for (int t = 0; t < tests.length; t++) {
            int[] a = tests[t];
            int[] result = new int[a.length];
            int count = 0;
            for (int i = 0; i < a.length; i++) {
                boolean duplicate = false;
                for (int j = 0; j < count; j++) {
                    if (result[j] == a[i]) {
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                    result[count] = a[i];
                    count++;
                }
            }
            System.out.print("Test " + (t + 1) + " -> [");
            for (int i = 0; i < count; i++) {
                System.out.print(result[i]);
                if (i < count - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}
