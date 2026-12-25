class Solution {
    public boolean search(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
            if(map.containsKey(target)){
                return true;
            }
            
        }return false;
    }
}