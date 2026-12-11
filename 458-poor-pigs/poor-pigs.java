class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int rounds = minutesToTest / minutesToDie;

        int pigs = 0;
        long capacity = 1;

        while (capacity < buckets) {
            pigs++;
            capacity *= (rounds + 1);
        }

        return pigs;
    }
}