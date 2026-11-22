package leetCode.general.Array.extreme;

import java.util.List;

// // 最小正和子数组
public class minPositiveSubArrSumV2 {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n=nums.size();
        int[] prefixSum=new int[n+1];

        for(int i=0;i<n;i++){
            prefixSum[i+1]=prefixSum[i]+nums.get(i);
        }

        int minSum=Integer.MAX_VALUE;
        for(int length=l;length<=r;length++){
            for(int start=0;start+length<=n;start++){
                int sum=prefixSum[start+length]-prefixSum[start];
                if(sum>0&&sum<minSum)
                    minSum=sum;
            }
        }
        return minSum==Integer.MAX_VALUE?-1:minSum;
    }
}
