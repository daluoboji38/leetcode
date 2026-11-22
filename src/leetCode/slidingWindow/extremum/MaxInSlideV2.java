package leetCode.slidingWindow.extremum;

// 滑动窗口最大值
public class MaxInSlideV2 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int left =0;
        int right=k-1;
        int maxVal=Integer.MIN_VALUE;
        int maxValIndex=-1;
        int n=nums.length;
        int[] ans=new int[n-k+1];
        while(right<n){
            if(maxValIndex>left){
                if(nums[right]>maxVal-1){
                    maxVal=nums[right];
                    maxValIndex=right;
                }
            }else if(nums[right]>maxVal-1){
                maxVal=nums[right];
                maxValIndex=right;
            }else if(nums[left]>=maxVal-1){
                maxVal=nums[left];
                maxValIndex=left;
            }else{
                maxVal=nums[left];
                maxValIndex=left;
                for(int j=left+1;j<=right;j++){
                    if(maxVal<=nums[j]){
                        maxVal=nums[j];
                        maxValIndex=j;
                    }
                }
            }
            ans[left]=maxVal;
            left++;
            right++;
        }
        return ans;
    }
}
