class Solution {
    public int cutOffTree(List<List<Integer>> forest) {
        int m = forest.size();
        int n = forest.get(0).size();

        List<int[]> trees = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (forest.get(i).get(j) > 1) {
                    trees.add(new int[]{forest.get(i).get(j), i, j});
                }
            }
        }

        trees.sort((a, b) -> Integer.compare(a[0], b[0]));

        int totalSteps = 0;
        int sr = 0, sc = 0;

        for (int[] tree : trees) {
            int distance = bfs(forest, sr, sc, tree[1], tree[2]);

            if (distance == -1) {
                return -1;
            }

            totalSteps += distance;

            sr = tree[1];
            sc = tree[2];
        }

        return totalSteps;
    }

    private int bfs(List<List<Integer>> forest, int sr, int sc, int tr, int tc) {
        int m = forest.size();
        int n = forest.get(0).size();

        boolean[][] visited = new boolean[m][n];

        int[][] directions = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{sr, sc});
        visited[sr][sc] = true;

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();

                int r = curr[0];
                int c = curr[1];

                if (r == tr && c == tc) {
                    return steps;
                }

                for (int[] dir : directions) {
                    int nr = r + dir[0];
                    int nc = c + dir[1];

                    if (nr >= 0 && nr < m &&
                        nc >= 0 && nc < n &&
                        !visited[nr][nc] &&
                        forest.get(nr).get(nc) != 0) {

                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}