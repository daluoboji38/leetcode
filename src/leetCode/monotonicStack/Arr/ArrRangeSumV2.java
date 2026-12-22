package leetCode.monotonicStack.Arr;
// 子数组范围和
public class ArrRangeSumV2 {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax=0;
        long sumMin=0;
        int[] st=new int[n];
        int top=0;
        for(int i=0;i<=n;i++){
            int v=i==n?Integer.MAX_VALUE:nums[i];
            while(top>0&&nums[st[top-1]]<v){
                int j=st[--top];
                int left=top==0? -1:st[top-1];
                sumMax+=(long) nums[j]*(i-j)*(j-left);
            }
            if(i<n)st[top++]=i;
        }
        top=0;
        for(int i=0;i<=n;i++){
            int v=i==n?Integer.MIN_VALUE:nums[i];
            while(top>0&&nums[st[top-1]]>v){
                int j=st[--top];
                int left=top==0? -1:st[top-1];
                sumMin+=(long) nums[j]*(i-j)*(j-left);
            }
            if(i<n)st[top++]=i;
        }
        return sumMax-sumMin;
    }
}