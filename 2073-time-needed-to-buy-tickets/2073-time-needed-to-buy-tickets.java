class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> index = new LinkedList<>();

        int count = 0;

        for (int i = 0; i < tickets.length; i++) {
            q.offer(tickets[i]);
            index.offer(i);
        }

        while (!q.isEmpty()) {

            int val = q.poll();
            int idx = index.poll();

            val--;
            count++;

            if (val == 0) {
                if (idx == k) {
                    return count;
                }
            } else {
                q.offer(val);
                index.offer(idx);
            }
        }

        return count;
    }
}