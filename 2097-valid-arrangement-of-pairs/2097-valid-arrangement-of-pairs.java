
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        for(int i = 0; i < pairs.length; i++) {

            int u = pairs[i][0];
            int v = pairs[i][1];

            map.putIfAbsent(u, new ArrayList<>());
            map.get(u).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for(int key : degree.keySet()) {
            if(degree.get(key) == 1) {
                start = key;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        ArrayList<int[]> ans = new ArrayList<>();

        st.push(start);

        while(!st.isEmpty()) {

            int curr = st.peek();

            if(map.containsKey(curr) && !map.get(curr).isEmpty()) {

                int next = map.get(curr).remove(map.get(curr).size()-1);

                st.push(next);
            }
            else {

                int v = st.pop();

                if(!st.isEmpty()) {
                    ans.add(new int[]{st.peek(), v});
                }
            }
        }

        int[][] result = new int[ans.size()][2];

        for(int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(ans.size()-1-i);
        }

        return result;
    }
}