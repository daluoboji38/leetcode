package leetCode.slidingWindow.find;
// 最长乘积等价子数组
public class longestProdEqualSubArr {
    public int maxLength(int[] nums) {
        // The k numbers must be pairwise coprime.
        int ans=2;
        int mul=1;
        int left=0;
        for(int right=0;right<nums.length;right++){
            while(gcd(nums[right],mul)>1){
                mul/=nums[left];
                left++;
            }
            mul*=nums[right];
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }

    private int gcd(int a,int b){
        while(a!=0){
            int tmp=a;
            a=b%a;
            b=tmp;
        }
        return b;
    }
}
