class Solution {
    public long maxProduct(int[] nums) {
        long min1 = Integer.MAX_VALUE;
        long min2 = Integer.MAX_VALUE;

        long max1 = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;

        for (int num : nums) {
            if (min1 > num) {
                min2 = min1;
                min1 = num;
            } else if (min2 > num) {
                min2 = num;
            }

            if (max1 < num) {
                max2 = max1;
                max1 = num;
            } else if (max2 < num) {
                max2 = num;
            }
        }
        long output = Math.max(Math.max(min1 * min2 * 100000, max1 * max2 * 100000), min1 * max1 * (-100000));
        return output;

    }
}