public class Q02_PalindromeNumber {
    static boolean isPalindrome(int n) {
        int original = n;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return original == rev;
    }
    public static void main(String[] args) {
        int[] tests = {121, 123, 1221};
        for (int i = 0; i < tests.length; i++) {
            if (isPalindrome(tests[i]))
                System.out.println(tests[i] + " -> Palindrome");
            else
                System.out.println(tests[i] + " -> Not Palindrome");
        }
    }
}
