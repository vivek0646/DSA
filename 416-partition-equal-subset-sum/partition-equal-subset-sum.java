class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        if (sum % 2 != 0) {
            return false;
        }
        boolean[] dp = new boolean[sum / 2 + 1];
        dp[0] = true;
        for (int x : nums) {
            for (int j = sum / 2; j >= x; j--) {
                dp[j] |= dp[j - x];
            }
        }
        return dp[sum / 2];
    }
}