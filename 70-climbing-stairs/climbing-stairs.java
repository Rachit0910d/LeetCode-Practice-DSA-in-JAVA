class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return climbStairsHelper(0, n, dp);
    }

    public int climbStairsHelper(int i, int n, int[] dp) {
        if (i == n)
            return 1;

        if(i > n) return 0;

        if (dp[i] != -1) {
            return dp[i];
        }
        dp[i] = climbStairsHelper(i+1, n, dp) + climbStairsHelper(i+2, n, dp);
        return dp[i];
    }
}