package leetCode.slidingWindow.heap;

import java.util.ArrayDeque;
import java.util.Deque;

// 统计 K 次操作以内得到非递减子数组的数目
public class cntNondecreaseSubarrAfterKV2 {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long ans=0;
        long cnt=0;
        Deque<int[]> q = new ArrayDeque<>();// {value,size}
        int r=n-1;
        for(int l=n-1;l>=0;l--){
            int x=nums[l];
            int size=1;
            while(!q.isEmpty()&&x>q.peekFirst()[0]){
                int[] tree=q.pollFirst();
                int v=tree[0];
                int sz=tree[1];
                size+=sz;
                cnt+=(long)(x-v)*sz;
            }
            q.offerFirst(new int[]{x,size});

            while(cnt>k){
                int[] tree= q.peekLast();
                cnt-=tree[0]-nums[r];
                r--;
                tree[1]--;
                if(tree[1]==0){
                    q.pollLast();
                }
            }
            ans+=r-l+1;
        }
        return ans;
    }
}
