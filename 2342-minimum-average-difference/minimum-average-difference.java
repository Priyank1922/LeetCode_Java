class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
for (int num : nums)totalSum += num;
         long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);
            long rightAvg = 0;

if (i != nums.length - 1) rightAvg = (totalSum - prefixSum)/ (nums.length - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}