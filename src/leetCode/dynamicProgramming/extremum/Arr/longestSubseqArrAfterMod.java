package leetCode.dynamicProgramming.extremum.Arr;

import java.util.Arrays;

// 修改数组后最大化数组中的连续元素数目
public class longestSubseqArrAfterMod {
    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        int f0=0,f1=0,f2=0;// x-1,x,x+1
        int pre=0,ans=0;
        for(int x:nums){
            if(x==pre+1){
                f0=f1;
                f1=f2;
            }else if(x==pre+2){
                f0=f2;
                f1=0;
            }else if(x>pre+2){
                f0=0;
                f1=0;
            }
            f2=f1+1;
            f1=f0+1;
            ans=Math.max(ans,Math.max(f1,f2));
            pre=x;
        }
        return ans;
    }
}
