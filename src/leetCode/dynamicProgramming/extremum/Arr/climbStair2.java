package leetCode.dynamicProgramming.extremum.Arr;

import java.util.Arrays;

// 爬楼梯 II
public class climbStair2 {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<=i+3&&j<=n;j++){
                dp[j]=Math.min(dp[j],dp[i]+costs[j-1]+(j-i)*(j-i));
            }
        }
        return dp[n];
    }
}
