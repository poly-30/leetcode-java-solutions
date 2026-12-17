class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, Math.max(left[i - 1] + 1, right[i + 1] + 1));

            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                long step = diff / 2;
                int mergedLen = 3;

                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == step) {
                    mergedLen += left[i - 1] - 1;
                }
                if (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == step) {
                    mergedLen += right[i + 1] - 1;
                }

                ans = Math.max(ans, mergedLen);
            }
        }

        return ans;
    }
}
