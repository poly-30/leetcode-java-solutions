class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        // Initialize Union-Find structure
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] ans = new boolean[m];

        for (int i = 0; i < m; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            if (rootU == rootV) {
                // Already in the same friend group
                ans[i] = true;
            } else {
                boolean isValid = true;
                // Check if merging rootU and rootV violates any restriction
                for (int[] res : restrictions) {
                    int rootX = find(res[0]);
                    int rootY = find(res[1]);

                    if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                        isValid = false;
                        break;
                    }
                }

                ans[i] = isValid;
                if (isValid) {
                    parent[rootU] = rootV; // Merge the two friend groups
                }
            }
        }

        return ans;
    }

    // Find with path compression
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
