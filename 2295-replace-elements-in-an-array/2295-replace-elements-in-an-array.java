import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valToIndex = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int index = valToIndex.get(oldVal);
            nums[index] = newVal;
            
            valToIndex.remove(oldVal);
            valToIndex.put(newVal, index);
        }
        
        return nums;
    }
}
