
class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int max = Integer.MIN_VALUE;

        // Add first element of every list
        for (int i = 0; i < nums.size(); i++) {
            int val = nums.get(i).get(0);

            pq.offer(new int[]{val, i, 0});
            max = Math.max(max, val);
        }

        int rangeStart = 0;
        int rangeEnd = Integer.MAX_VALUE;

        while (pq.size() == nums.size()) {

            int[] curr = pq.poll();

            int min = curr[0];
            int listIndex = curr[1];
            int elementIndex = curr[2];

            // Update the smallest range
            if (max - min < rangeEnd - rangeStart) {
                rangeStart = min;
                rangeEnd = max;
            }

            // Move to next element in the same list
            if (elementIndex + 1 < nums.get(listIndex).size()) {

                int next = nums.get(listIndex).get(elementIndex + 1);

                pq.offer(new int[]{
                    next, listIndex, elementIndex + 1
                });

                max = Math.max(max, next);

            } else {
                break;
            }
        }

        return new int[]{rangeStart, rangeEnd};
    }
}