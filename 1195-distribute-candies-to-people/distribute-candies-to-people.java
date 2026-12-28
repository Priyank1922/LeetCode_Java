class Solution {
    public int[] distributeCandies(int candies, int num_people) {

        int[] ans = new int[num_people];

        int give = 1;
        int i = 0;

        while (candies > 0) {

            int distribute = Math.min(candies, give);

            ans[i] += distribute;
            candies -= distribute;

            give++;
            i = (i + 1) % num_people;
        }

        return ans;
    }
}