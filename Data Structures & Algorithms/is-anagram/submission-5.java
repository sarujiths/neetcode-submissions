class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        return getFreqMap(s).equals(getFreqMap(t));
    }

    private String getFreqMap(String input) {
        int[] arr = new int[26];
        for (char ch : input.toCharArray()) {
            arr[ch - 'a']++;
        }
        return Arrays.toString(arr);
    }
}
