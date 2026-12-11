package leetCode.general.Array.extreme;

public class minAvgDiff {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int num:nums){
            total+=num;
        }
        long minDiff=total/n;
        int ans=n-1;
        long s=0;
        for(int i=n-1;i>0;i--){
            s+=nums[i];
            long diff=Math.abs((total-s)/i-s/(n-i));
            if(diff<=minDiff){
                minDiff=diff;
                ans=i-1;
            }
        }
        return ans;
    }
}
