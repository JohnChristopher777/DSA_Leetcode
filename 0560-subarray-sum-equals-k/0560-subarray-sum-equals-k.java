class Solution {
    public int subarraySum(int[] nums, int k) {
        Map <Integer, Integer> count = new HashMap<>();

        count.put(0,1);

        int subarray = 0;
        int sum = 0;

        for(int n: nums){
            sum +=n;
            subarray += count.getOrDefault(sum-k, 0);
            count.put(sum, count.getOrDefault(sum, 0) + 1);
        }
        
        return subarray;
    }
}