/** Counts (possibly overlapping) occurrences of one string inside another, recursively. */
public class SubstringCounter {
    public static int countSubstring(String str1, String str2) {
        if (str2.length() == 0 || str1.length() < str2.length()) {
            return 0;
        }

        String beginning = str1.substring(0, str2.length());
        int match = 0;
        if (beginning.equals(str2)) {
            match = 1;
        }

        return match + countSubstring(str1.substring(1), str2);
    }

    public static void main(String[] args) {
        System.out.println(countSubstring("aabaa", "aa"));
        System.out.println(countSubstring("abcdef", "xyz"));
        System.out.println(countSubstring("abababab", "ab"));
        System.out.println(countSubstring("abcabcabc", "abc"));
        System.out.println(countSubstring("banana", "na"));
        System.out.println(countSubstring("thisisjustatest", "test"));
        System.out.println(countSubstring("ababa", "ab"));
        System.out.println(countSubstring("aaa", "a"));
        System.out.println(countSubstring("aaaaa", "aaa"));
    }
}