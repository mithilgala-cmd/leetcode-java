class Solution {
    public long maximumScoreAfterOperations(int[][] edges, int[] values) {
        int n = values.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        long totalSum = 0;
        for (int val : values) {
            totalSum += val;
        }

        long minLeftBehind = dfs(0, -1, adj, values);
        return totalSum - minLeftBehind;
    }

    private long dfs(int node, int parent, List<List<Integer>> adj, int[] values) {
        long childrenSum = 0;
        boolean isLeaf = true;

        for (int neighbor : adj.get(node)) {
            if (neighbor != parent) {
                isLeaf = false;
                childrenSum += dfs(neighbor, node, adj, values);
            }
        }

        if (isLeaf) {
            return values[node];
        }
        return Math.min((long) values[node], childrenSum);
    }
}