import java.util.*;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            long x = nums[i];

            Long ceil = set.ceiling(x);
            if (ceil != null && ceil - x <= valueDiff) {
                return true;
            }

            Long floor = set.floor(x);
            if (floor != null && x - floor <= valueDiff) {
                return true;
            }

            set.add(x);

            if (i >= indexDiff) {
                set.remove((long) nums[i - indexDiff]);
            }
        }

        return false;
    }
}