package leetCode.general.Array.cnt;

import java.util.Arrays;

// 和为奇数的子数组数目
public class oddSumSubArr {
    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        int[] cnt=new int[2];
        int s=0;
        long ans=0;
        for(int x:arr){
            cnt[s]++;
            s=(s+x)&1;
            ans+=cnt[s^1];
        }
        return (int)(ans%MOD);
    }
}
