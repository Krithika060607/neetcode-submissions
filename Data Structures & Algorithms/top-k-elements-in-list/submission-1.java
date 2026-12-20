class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map= new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int[] res=new int[k];
        for(int i=0;i<k;i++){
            int maxFreq = 0;
            int bestNum = 0;
            for (int num : map.keySet()) {
                if (map.get(num) > maxFreq) {
                    maxFreq = map.get(num);
                    bestNum = num;
                }
            } 
            res[i] = bestNum;
            map.remove(bestNum);
        }
        return res;
    }
}

