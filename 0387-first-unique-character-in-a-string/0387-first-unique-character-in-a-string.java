class Solution {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];
        Queue<Character> q=new LinkedList<>();
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            q.offer(s.charAt(i));
        }

        // Step 2: Find first unique character
        while(!q.isEmpty()){
            if (freq[q.peek() - 'a'] == 1) {
                return s.indexOf(q.peek());
            }
            q.poll();
        }

        return -1;
    }
}