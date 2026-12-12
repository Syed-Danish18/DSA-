class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }
        return (long) max1 * max2 * 100000;
    }
}
