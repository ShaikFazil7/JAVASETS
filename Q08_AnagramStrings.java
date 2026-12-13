public class Q08_AnagramStrings {
    static boolean isAnagram(String a, String b) {
        int[] count = new int[256];
        int lenA = 0, lenB = 0;
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if (c == ' ') continue;
            if (c >= 'A' && c <= 'Z') c = (char) (c + 32); // to lower case
            count[c]++;
            lenA++;
        }
        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            if (c == ' ') continue;
            if (c >= 'A' && c <= 'Z') c = (char) (c + 32);
            count[c]--;
            lenB++;
        }
        if (lenA != lenB) return false;
        for (int i = 0; i < 256; i++) {
            if (count[i] != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String[] first = {"listen", "hello", "Dormitory"};
        String[] second = {"silent", "world", "Dirty room"};
        for (int i = 0; i < first.length; i++) {
            if (isAnagram(first[i], second[i]))
                System.out.println(first[i] + ", " + second[i] + " -> Anagram");
            else
                System.out.println(first[i] + ", " + second[i] + " -> Not Anagram");
        }
    }
}
