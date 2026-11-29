
class Solution {
    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int j = 0; j < restrictions.length; j++) {

                int x = restrictions[j][0];
                int y = restrictions[j][1];

                int rootX = find(x);
                int rootY = find(y);

                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[rootU] = rootV;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
