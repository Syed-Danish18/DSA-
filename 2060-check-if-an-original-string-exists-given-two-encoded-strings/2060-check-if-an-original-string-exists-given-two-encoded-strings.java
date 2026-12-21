
class Solution {
    HashSet<String> set = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0);
    }

    public boolean solve(String s1, String s2,
                         int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (set.contains(key)) {
            return false;
        }

        set.add(key);

        int num = 0;

        // Digit processing in s1
        for (int k = i; k < s1.length() &&
             Character.isDigit(s1.charAt(k)); k++) {

            num = num * 10 + s1.charAt(k) - '0';

            if (solve(s1, s2, k + 1, j, diff + num))
                return true;
        }

        num = 0;

        // Digit processing in s2
        for (int k = j; k < s2.length() &&
             Character.isDigit(s2.charAt(k)); k++) {

            num = num * 10 + s2.charAt(k) - '0';

            if (solve(s1, s2, i, k + 1, diff - num))
                return true;
        }

        // s1 has extra unknown characters
        if (diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            if (solve(s1, s2, i, j + 1, diff - 1))
                return true;
        }

        // s2 has extra unknown characters
        if (diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            if (solve(s1, s2, i + 1, j, diff + 1))
                return true;
        }

        // Both characters match
        if (diff == 0 && i < s1.length() &&
            j < s2.length() &&
            s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, 0))
                return true;
        }

        return false;
    }
}