class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean inc = true;
        boolean desc = true;

        for(int i = 1 ; i < nums.length ; i++){
            if(nums[i]<nums[i-1]) inc = false;
            if(nums[i]>nums[i-1]) desc = false;
        }

        return inc || desc;
    }
}