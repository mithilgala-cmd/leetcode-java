class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int currentLights = 0;
        int addedBulbs = 0;
        int i = 0;

        while (i < n) {
            currentLights += diff[i];
            if (currentLights == 0) {
                addedBulbs++;
                int nextPos = i + 3;
                while (i < n && i < nextPos) {
                    if (i > 0 && i != nextPos - 3) {
                        currentLights += diff[i];
                    }
                    i++;
                }
            } else {
                i++;
            }
        }
        return addedBulbs;
    }
}