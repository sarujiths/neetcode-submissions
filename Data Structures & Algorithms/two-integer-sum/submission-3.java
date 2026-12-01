class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        int rem;
        for (int i = 0; i < nums.length ; i++) {
            rem = target - nums[i];
            if (seen.containsKey(rem))
                return new int[]{seen.get(rem), i};
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
