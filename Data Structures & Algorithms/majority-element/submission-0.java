class Solution {
    public int majorityElement(int[] nums) {
        int i ,count=0; int candidate =nums[0];
        for(i=0;i<nums.length;i++){

            if(nums[i]==candidate){
                count++;
            }else{
            count--;}
            if(count==0){
                candidate =nums[i+1];
            }
        }
        return candidate;
    }
}