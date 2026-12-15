class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                // Check if (r1, c1) is the top-left corner of a farmland group
                if (land[r1][c1] == 1 && 
                   (r1 == 0 || land[r1 - 1][c1] == 0) && 
                   (c1 == 0 || land[r1][c1 - 1] == 0)) {
                    
                    int r2 = r1;
                    int c2 = c1;

                    // Expand downwards to find the bottom boundary
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    // Expand rightwards to find the right boundary
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
