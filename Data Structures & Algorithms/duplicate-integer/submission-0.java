class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer , Integer> seen = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            int duplicate = nums[i];
            if(seen.containsKey(duplicate)){
                return true;
            }
            seen.put(nums[i] , i);  
        }
        return false;
    }
}