class Solution {
    public int rob(int[] nums) {
        int[][] dp = new int[nums.length][2];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = -1;
            dp[i][1] = -1;
        }

        return robHelper(nums, 0, dp, 1);
    }

    public int robHelper(int[] nums, int i, int[][] dp, int free){
        if(i == nums.length){
            return 0;
        }

        if(dp[i][free] != -1){
            return dp[i][free];
        }


        if(free == 0){
            return dp[i][free] =  robHelper(nums, i+1, dp, 1);
        }

        int c1 = nums[i] + robHelper(nums, i+1, dp, 0);
        int c2 = robHelper(nums, i+1, dp, free);

        return dp[i][free] =  Math.max(c1, c2);
    }
}