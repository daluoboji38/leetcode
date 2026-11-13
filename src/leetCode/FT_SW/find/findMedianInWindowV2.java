package leetCode.FT_SW.find;

import java.util.Arrays;

// FT_SW: sliding window and fenwich tree
// 滑动窗口中位数
public class findMedianInWindowV2 {
    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] res=new double[n-k+1];

        int[] sorted=nums.clone();
        Arrays.sort(sorted);
        int m=0;
        for(int i=0;i<n;i++){
            if(i==0 || sorted[i]!=sorted[i-1]){sorted[m++]=sorted[i];}
        }

        int[] ranks=new int[n];
        for(int i=0;i<n;i++){
            ranks[i]=Arrays.binarySearch(sorted,0,m,nums[i])+1;
        }

        // fenwich tree
        int[] bit=new int[m+1];
        int bitMask=Integer.highestOneBit(m);

        for(int i=0;i<k;i++){
            add(bit,ranks[i],1);
        }

        for(int i=k;i<=n;i++){
            if((k&1)==1){
                int r=findKth(bit,bitMask,m,(k+1)/2);
                res[i-k]=sorted[r-1];
            }else{
                int r1=findKth(bit,bitMask,m,k/2);
                int r2=findKth(bit,bitMask,m,k/2+1);
                res[i-k]=((double)sorted[r1-1]+sorted[r2-1])/2.0;
            }
            if(i<n){
                add(bit,ranks[i-k],-1);
                add(bit,ranks[i],1);
            }
        }
        return res;
    }

    private void add(int[]bit, int idx, int delta){
        for(int i=idx;i<bit.length;i+=i&-i)
            bit[i]+=delta;
    }

    private int findKth(int[] bit,int bitMask,int m,int k){
        int idx=0;
        for(int step=bitMask;step>0;step>>=1){
            int next=idx+step;
            if(next<=m && bit[next]<k){
                k-=bit[next];
                idx=next;
            }
        }
        return idx+1;
    }
}
