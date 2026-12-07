class Solution {
/*
     1  2  4  6
P    1  2  8 48
S   48 48 24  6

*/
    public int[] productExceptSelf(int[] nums) {
        if (nums.length < 2) {
            return nums;
        }

        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        
        prefix[0] = nums[0];
        for (int i=1; i < n; i++) {
            prefix[i] = prefix[i-1] * nums[i];
        }
        suffix[n - 1] = nums[n - 1];
        for (int i=n-2; i >= 0; i--) {
            suffix[i] = suffix[i+1] * nums[i];
        }

        int[] result = new int[n];
        int product;
        for (int i=0; i<n ; i++) {
            product = 1;
            if (i > 0) {
                product *= prefix[i-1];
            }
            if (i < n-1) {
                product *= suffix[i+1];
            }
            result[i] = product;
        }
        return result;
    }
}  
