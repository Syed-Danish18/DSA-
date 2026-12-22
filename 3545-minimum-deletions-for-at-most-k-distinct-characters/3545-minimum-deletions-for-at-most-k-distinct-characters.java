class Solution {
    public int minDeletion(String s, int k) {
        int count = 0;
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int unique = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                unique++;
            }
        }
        if (unique <= k) {
            return 0;
        }
        int deletion = unique - k;
        Arrays.sort(freq);
        int i = 26 - unique;
        while (deletion != 0) {
            count += freq[i];
            i++;
            deletion--;
        }
        return count;
    }
}
