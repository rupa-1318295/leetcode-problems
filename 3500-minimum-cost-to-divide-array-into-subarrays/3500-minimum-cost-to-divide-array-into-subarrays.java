class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1]; // dp[n] = 0

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long costPrefixBeforeI = prefCost[i];

            for (int r = i; r < n; r++) {
                long numsUpToR = prefNums[r + 1];
                long segCost = prefCost[r + 1] - costPrefixBeforeI;
                long suffixCostAfterR = totalCost - prefCost[r + 1];

                long cur = (numsUpToR + k) * segCost
                         + k * suffixCostAfterR
                         + dp[r + 1];

                if (cur < best) {
                    best = cur;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}