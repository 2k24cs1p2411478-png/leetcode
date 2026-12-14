
class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > max1) {
                max2 = max1;
                max1 = nums[i];
            } else if (nums[i] > max2) {
                max2 = nums[i];
            }

            if (nums[i] < min1) {
                min2 = min1;
                min1 = nums[i];
            } else if (nums[i] < min2) {
                min2 = nums[i];
            }
        }

        long ans1 = (long) max1 * max2 * 100000;
        long ans2 = (long) min1 * min2 * 100000;
        long ans3 = (long) max1 * min1 * -100000;
        long ans4 = (long) max1 * min1 * 100000;

        return Math.max(Math.max(ans1, ans2),
                        Math.max(ans3, ans4));
    }
}
