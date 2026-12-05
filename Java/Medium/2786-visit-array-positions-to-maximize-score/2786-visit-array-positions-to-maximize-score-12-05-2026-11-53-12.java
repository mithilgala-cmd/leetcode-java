class Solution {
    public long maxScore(int[] nums, int x) {
        long evenMax = nums[0] % 2 == 0 ? nums[0] : nums[0] - x;
        long oddMax = nums[0] % 2 != 0 ? nums[0] : nums[0] - x;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                evenMax = Math.max(evenMax, oddMax - x) + nums[i];
            } else {
                oddMax = Math.max(oddMax, evenMax - x) + nums[i];
            }
        }
        return Math.max(evenMax, oddMax);
    }
}