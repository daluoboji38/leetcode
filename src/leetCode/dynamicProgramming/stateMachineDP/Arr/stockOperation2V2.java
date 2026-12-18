package leetCode.dynamicProgramming.stateMachineDP.Arr;

public class stockOperation2V2 {

    // dp[i][0] represents the maximum profit when we hold share at day i
    // dp[i][1] represents the maximum profit when we don't hold share at day i

    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        dp[0][0] = -prices[0];
        dp[0][1] = 0;
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], -prices[i] + dp[i - 1][1]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] + prices[i]);
        }
        return dp[n - 1][1];
    }
}
