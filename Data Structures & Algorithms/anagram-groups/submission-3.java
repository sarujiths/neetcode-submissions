class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap<>();
        for (String str : strs) {
            String freq = getFreqString(str);
            result.computeIfAbsent(freq, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList(result.values());
    }
    private String getFreqString(String inp) {
        int[] arr = new int[26];
        for (char ch : inp.toCharArray()) {
            arr[ch - 'a']++;
        }
        return Arrays.toString(arr);
    }
}
