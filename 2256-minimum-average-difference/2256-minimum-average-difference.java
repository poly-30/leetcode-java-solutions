class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        int minDiff = Integer.MAX_VALUE;
        
        long prefixSum = 0;
        long suffixSum = 0;
        for (int num : nums) {
            suffixSum += num;
        }
        
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            suffixSum -= nums[i];
            
            int prefixAvg = (int) (prefixSum / (i + 1));
            int suffixAvg = (i == n - 1) ? 0 : (int) (suffixSum / (n - 1 - i));
            
            int diff = Math.abs(prefixAvg - suffixAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        
        return ans;
    }
}
