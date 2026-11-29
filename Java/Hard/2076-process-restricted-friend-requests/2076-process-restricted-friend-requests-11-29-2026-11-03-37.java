class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int uRoot = find(requests[i][0]);
            int vRoot = find(requests[i][1]);

            if (uRoot == vRoot) {
                result[i] = true;
                continue;
            }

            boolean isAllowed = true;
            for (int[] restriction : restrictions) {
                int xRoot = find(restriction[0]);
                int yRoot = find(restriction[1]);

                if ((xRoot == uRoot && yRoot == vRoot) || (xRoot == vRoot && yRoot == uRoot)) {
                    isAllowed = false;
                    break;
                }
            }

            if (isAllowed) {
                union(uRoot, vRoot);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int rootX, int rootY) {
        if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}