class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length, best = 1, prevLen = 0, start = 0;
        while (start < n) {
            int end = start;
            while (end + 1 < n && nums[end] <= nums[end + 1]) end++;
            int curLen = end - start + 1;
            best = Math.max(best, Math.min(n, curLen + 1));
            if (start > 0 && (prevLen == 1 || curLen == 1 || nums[start - 2] <= nums[start] || nums[start - 1] <= nums[start + 1])) best = Math.max(best, prevLen + curLen);
            prevLen = curLen;
            start = end + 1;
        }
        return best;
    }
}
