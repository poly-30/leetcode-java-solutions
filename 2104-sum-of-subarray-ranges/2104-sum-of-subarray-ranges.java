import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        long maxSum = sumOfSubarrayMaxs(nums);
        
        for (int i = 0; i < nums.length; i++) {
            nums[i] = -nums[i];
        }
        long negatedMinSum = sumOfSubarrayMaxs(nums);
        
        return maxSum + negatedMinSum;
    }

    private long sumOfSubarrayMaxs(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                left[i] = stack.peek();
            }
            stack.push(i);
        }

        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                right[i] = stack.peek();
            }
            stack.push(i);
        }

        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) (i - left[i]) * (right[i] - i) * nums[i];
        }
        return total;
    }
}
