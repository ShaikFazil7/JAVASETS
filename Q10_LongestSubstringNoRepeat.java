public class Q10_LongestSubstringNoRepeat {
    static int longest(String s) {
        int[] last = new int[256];
        for (int i = 0; i < 256; i++) last[i] = -1;
        int best = 0;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (last[c] >= start) {
                start = last[c] + 1;
            }
            last[c] = i;
            int len = i - start + 1;
            if (len > best) best = len;
        }
        return best;
    }
    public static void main(String[] args) {
        String[] tests = {"abcabcbb", "pwwkew", "abcd"};
        for (int i = 0; i < tests.length; i++)
            System.out.println(tests[i] + " -> " + longest(tests[i]));
    }
}
