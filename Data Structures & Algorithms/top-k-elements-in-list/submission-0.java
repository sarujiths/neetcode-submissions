class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        List<Integer>[] bucket = new List[nums.length + 1];
        for (int i=0; i<bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (int num : nums) {
            frequency.merge(num, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()){
            bucket[entry.getValue()].add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = bucket.length -1; i > 0; i--) {
            for (int n : bucket[i]){
                result[index++] = n;
                if (index == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
