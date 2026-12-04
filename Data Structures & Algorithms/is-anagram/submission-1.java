class Solution {
    public static boolean isAnagram(String s, String t) {
        // Check if both strings have the same length
        if (s.length() != t.length()) {
            return false;
        }

        // Convert strings into character arrays
        char[] str1 = s.toCharArray();
        char[] str2 = t.toCharArray();

        // Sort both character arrays
        Arrays.sort(str1);
        Arrays.sort(str2);

        // Compare the sorted arrays
        return Arrays.equals(str1, str2);
    }

    public static void main(String[] args) {
        String s = "listen";
        String t = "silent";

        System.out.println(isAnagram(s, t));
    }
}