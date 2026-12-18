package leetCode.dynamicProgramming.stateMachineDP.Arr;

// 替换至多一个元素后最长非递减子数组
public class replaceOneToNonDecreasing {
    public int longestSubarray(int[] nums) {
        int pre0=0,f0=1,f1=1;// f0 could not replace, f1 could replace
        int ans=1;
        for(int i=1;i<nums.length;i++){
            int tmp=f0;
            if(nums[i-1]<=nums[i]){
                f0++;
                f1++;
            }else{
                f0=1;
                f1=0;
            }
            if(i>=2&&nums[i-2]<=nums[i]){
                f1=Math.max(f1,pre0+2);
            }else{
                f1=Math.max(f1,2);
            }

            ans=Math.max(ans,Math.max(tmp+1,f1));
            pre0=tmp;
        }
        return ans;
    }
}
