class Solution {
    int[][][] dp;

    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        dp = new int[n][n][n];
        return solve(boxes, 0, n - 1, 0);
    }

    private int solve(int[] boxes, int l, int r, int k) {
        if (l > r) return 0;

        while (l < r && boxes[l] == boxes[l + 1]) {
            l++;
            k++;
        }

        if (dp[l][r][k] != 0) return dp[l][r][k];

        // Option 1: Remove the current group
        int ans = (k + 1) * (k + 1) + solve(boxes, l + 1, r, 0);

        
        for (int m = l + 1; m <= r; m++) {
            if (boxes[m] == boxes[l]) {
                int score = solve(boxes, l + 1, m - 1, 0)
                          + solve(boxes, m, r, k + 1);

                ans = Math.max(ans, score);
            }
        }

        return dp[l][r][k] = ans;
    }
}