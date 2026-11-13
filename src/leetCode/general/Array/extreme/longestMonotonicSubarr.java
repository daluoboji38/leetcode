package leetCode.general.Array.extreme;
// 最长的严格递增或递减子数组
public class longestMonotonicSubarr {
    public int longestMonotonicSubarray(int[] nums) {
        int ans=1, pre=0,cnt=1;
        for(int i=1;i<nums.length;i++){

            if((nums[i]-nums[i-1])!=0){
                if(cnt!=1 && (pre*(nums[i]-nums[i-1])<=0)){
                    cnt=2;
                }else {
                    cnt++;
                }
            }else{
                cnt=1;
            }
            pre=nums[i]-nums[i-1];
            ans=Math.max(ans,cnt);
        }
        return ans;
    }
}
