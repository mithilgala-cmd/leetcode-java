class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & pre[v]) == pre[v]) {
                    int next = mask | (1 << v);
                    int val = dp[mask] + score[v] * pos;
                    if (val > dp[next]) {
                        dp[next] = val;
                    }
                }
            }
        }
        return dp[total - 1];
    }
}