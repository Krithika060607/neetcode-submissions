class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int count = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                int len = right - left + 1;
                if (count == 0 || len < count) {
                    count = len;
                }
                sum -= nums[left];
                left++;
            }
        }
        return count;
    }
}