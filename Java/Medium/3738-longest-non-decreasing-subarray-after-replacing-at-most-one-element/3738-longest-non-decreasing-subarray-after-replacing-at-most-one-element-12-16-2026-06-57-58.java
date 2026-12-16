class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int prev2Dp0 = 0;
        int prevDp0 = 1;
        int prevDp1 = 1;
        int maxLen = 2;

        for (int i = 1; i < n; i++) {
            int dp0 = (nums[i] >= nums[i - 1]) ? prevDp0 + 1 : 1;

            int dp1 = 2;
            if (i >= 2 && nums[i - 2] <= nums[i]) {
                dp1 = Math.max(dp1, prev2Dp0 + 2);
            }
            if (nums[i - 1] <= nums[i]) {
                dp1 = Math.max(dp1, prevDp1 + 1);
            }

            maxLen = Math.max(maxLen, Math.max(dp0, Math.max(dp1, prevDp0 + 1)));

            prev2Dp0 = prevDp0;
            prevDp0 = dp0;
            prevDp1 = dp1;
        }
        return maxLen;
    }
}