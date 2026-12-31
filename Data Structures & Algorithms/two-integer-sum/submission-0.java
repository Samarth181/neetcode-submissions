class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int candidate = target - nums[i];
            if(mp.containsKey(candidate)){
                return new int[] {mp.get(candidate), i};
            }
            mp.put(nums[i], i);
        }
        return new int[]{};
    }
}
