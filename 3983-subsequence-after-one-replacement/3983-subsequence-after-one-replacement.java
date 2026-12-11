class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0;   // 0 replacement
        int k = 0;   // at most 1 replacement
        int j = 0;
        while (k < s.length() && j < t.length()) {
            if (s.charAt(k) == t.charAt(j)) {
                k++;
            }
            k = Math.max(k, i + 1);   // s[i] ko t[j] bana do
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return k == s.length();
    }
}