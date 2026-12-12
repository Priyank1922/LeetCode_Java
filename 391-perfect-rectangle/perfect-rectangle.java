class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        long totalArea = 0;

        Set<String> set = new HashSet<>();

        for (int[] r : rectangles) {
            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);

            totalArea += (long) (r[2] - r[0]) * (r[3] - r[1]);

            String[] points = {
                r[0] + "," + r[1],
                r[0] + "," + r[3],
                r[2] + "," + r[1],
                r[2] + "," + r[3]
            };

            for (String p : points) {
                if (!set.add(p)) {
                    set.remove(p);
                }
            }
        }

        long expectedArea =
            (long) (maxX - minX) * (maxY - minY);

        if (totalArea != expectedArea) {
            return false;
        }

        Set<String> corners = new HashSet<>();
        corners.add(minX + "," + minY);
        corners.add(minX + "," + maxY);
        corners.add(maxX + "," + minY);
        corners.add(maxX + "," + maxY);

        return set.equals(corners);
    }
}