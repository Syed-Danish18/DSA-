class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() &&
                Character.toLowerCase(st.peek()) == Character.toLowerCase(ch) &&
                Character.isUpperCase(st.peek()) != Character.isUpperCase(ch)) {

                st.pop();
            } 
            else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}