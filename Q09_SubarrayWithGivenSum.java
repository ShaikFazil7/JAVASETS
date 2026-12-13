public class Q09_SubarrayWithGivenSum {
    static void findSubarray(int[] a, int target) {
        int start = 0;
        int sum = 0;
        for (int end = 0; end < a.length; end++) {
            sum = sum + a[end];
            while (sum > target && start <= end) {
                sum = sum - a[start];
                start++;
            }
            if (sum == target) {
                System.out.print("[");
                for (int i = start; i <= end; i++) {
                    System.out.print(a[i]);
                    if (i < end) System.out.print(", ");
                }
                System.out.println("]");
                return;
            }
        }
        System.out.println("Not found");
    }
    public static void main(String[] args) {
        int[][] arrays = {{1, 2, 3, 7, 5}, {1, 4, 20, 3, 10, 5}, {5, 1, 2, 3}};
        int[] targets = {12, 33, 6};
        for (int i = 0; i < arrays.length; i++) {
            System.out.print("Target " + targets[i] + " -> ");
            findSubarray(arrays[i], targets[i]);
        }
    }
}
