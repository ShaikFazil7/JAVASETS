public class Q07_CharacterFrequency {
    static void printFrequency(String s) {
        System.out.print(s + " -> ");
        boolean firstItem = true;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // skip if this character already appeared earlier
            boolean seen = false;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) {
                    seen = true;
                    break;
                }
            }
            if (seen) continue;
            int count = 0;
            for (int k = 0; k < s.length(); k++) {
                if (s.charAt(k) == c) count++;
            }
            if (!firstItem) System.out.print(", ");
            System.out.print(c + "=" + count);
            firstItem = false;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        printFrequency("banana");
        printFrequency("hello");
        printFrequency("programming");
    }
}
