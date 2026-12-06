class Solution {
    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : out.keySet()) {
            int outDeg = out.getOrDefault(node, 0);
            int inDeg = in.getOrDefault(node, 0);

            if (outDeg == inDeg + 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(path);

        int n = pairs.length;
        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node) {
        Deque<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pollFirst();
            dfs(next);
        }

        path.add(node);
    }
}