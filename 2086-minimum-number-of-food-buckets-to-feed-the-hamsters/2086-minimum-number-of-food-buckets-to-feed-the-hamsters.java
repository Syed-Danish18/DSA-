class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        int count = 0;
        int last = -2; 

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != 'H') continue;
            if (last == i - 1) continue;

            if (i + 1 < n && s.charAt(i + 1) == '.') {
                count++;
                last = i + 1;
            }
            else if (i > 0 && s.charAt(i - 1) == '.') {
                count++;
                last = i - 1;
            }
            else {
                return -1;
            }
        }
        return count;
    }
}