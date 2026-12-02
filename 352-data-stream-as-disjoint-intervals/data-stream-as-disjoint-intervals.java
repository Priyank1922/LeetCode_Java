class SummaryRanges {

    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {

        Integer left = map.floorKey(value);
        Integer right = map.ceilingKey(value);

        // already covered
        if (left != null && map.get(left) >= value) {
            return;
        }

        boolean mergeLeft =
                left != null && map.get(left) + 1 == value;

        boolean mergeRight =
                right != null && right - 1 == value;

        if (mergeLeft && mergeRight) {

            map.put(left, map.get(right));
            map.remove(right);

        } else if (mergeLeft) {

            map.put(left, value);

        } else if (mergeRight) {

            int end = map.get(right);
            map.remove(right);
            map.put(value, end);

        } else {

            map.put(value, value);
        }
    }

    public int[][] getIntervals() {

        int[][] ans = new int[map.size()][2];

        int i = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans[i][0] = entry.getKey();
            ans[i][1] = entry.getValue();
            i++;
        }

        return ans;
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */