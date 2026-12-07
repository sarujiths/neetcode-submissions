class Solution {
/*
     1  2  4  6
P    1  2  8 48
S   48 48 24  6

 1  1 2 8
48 24 6 1
*/
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        result[0] = 1;
        for (int i=1; i < n; i++) {
            result[i] = result[i-1] * nums[i-1];
        }
        int suffixProduct = 1;
        for (int i=n-1; i >= 0; i--) {
            result[i] = suffixProduct * result[i];
            suffixProduct *= nums[i];
        }
        return result;
    }
}  
