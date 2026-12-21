class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        boolean[][][] visited = new boolean[n1 + 1][n2 + 1][2000];
        return dfs(0, 0, 0, s1, s2, visited);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2, boolean[][][] visited) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;

        if (diff == 0 && i < n1 && j < n2 && !Character.isDigit(s1.charAt(i)) && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, 0, s1, s2, visited)) {
                return true;
            }
        }

        if (diff < 0 && i < n1 && !Character.isDigit(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1, s1, s2, visited)) {
                return true;
            }
        }

        if (diff > 0 && j < n2 && !Character.isDigit(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1, s1, s2, visited)) {
                return true;
            }
        }

        if (diff <= 0 && i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val, s1, s2, visited)) {
                    return true;
                }
            }
        }

        if (diff >= 0 && j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val, s1, s2, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
}