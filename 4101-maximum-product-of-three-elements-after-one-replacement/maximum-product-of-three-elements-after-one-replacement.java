class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;

        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        long abs1 = 0;
        long abs2 = 0;

        for (int num : nums) {
            long x = num;
            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }
if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
long abs = Math.abs(x);

            if (abs > abs1) {
                abs2 = abs1;
                abs1 = abs;
            } else if (abs > abs2) {
                abs2 = abs;
            }
        }
        long replace = abs1 * abs2 * 100000L;
        long original = Math.max(
            max1 * max2 * max3,
            max1 * min1 * min2
        );

        if (nums.length == 3) {
            return replace;
        }

        return Math.max(replace, original);
    }
}