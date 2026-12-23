class Solution {

    public int[][] outerTrees(int[][] trees) {

        Arrays.sort(trees, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });

        List<int[]> lower = new ArrayList<>();
        List<int[]> upper = new ArrayList<>();

        // Lower hull
        for (int[] p : trees) {

            while (lower.size() >= 2 &&
                   cross(lower.get(lower.size() - 2),
                         lower.get(lower.size() - 1), p) < 0) {

                lower.remove(lower.size() - 1);
            }

            lower.add(p);
        }

        // Upper hull
        for (int i = trees.length - 1; i >= 0; i--) {

            int[] p = trees[i];

            while (upper.size() >= 2 &&
                   cross(upper.get(upper.size() - 2),
                         upper.get(upper.size() - 1), p) < 0) {

                upper.remove(upper.size() - 1);
            }

            upper.add(p);
        }

        Set<String> set = new HashSet<>();
        List<int[]> ans = new ArrayList<>();

        for (int[] p : lower) {
            String key = p[0] + "," + p[1];

            if (set.add(key)) {
                ans.add(p);
            }
        }

        for (int[] p : upper) {
            String key = p[0] + "," + p[1];

            if (set.add(key)) {
                ans.add(p);
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }

    private int cross(int[] a, int[] b, int[] c) {

        return (b[0] - a[0]) * (c[1] - b[1])
             - (b[1] - a[1]) * (c[0] - b[0]);
    }
}