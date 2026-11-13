package leetCode.slidingWindow.heap;

import java.util.*;

// 统计 K 次操作以内得到非递减子数组的数目
public class cntNondecreaseSubarrAfterK {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        List<Integer>[] g=new ArrayList[n];
        Arrays.setAll(g,i->new ArrayList<>());
        int[] posR=new int[n];
        Arrays.fill(posR,n);// x=nums[i], the most close index greater than x on the right
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            int x=nums[i];
            while(!st.isEmpty()&&x>=nums[st.peek()]){
                posR[st.pop()]=i;
            }
            if(!st.isEmpty()){
            g[st.peek()].add(i);// heap top is the close index greater than x on the left
            }
            st.push(i);
        }

        long ans=0;
        int cnt=0;
        int l=0;
        Deque<Integer> q=new ArrayDeque<>();
        for(int r=0;r<n;r++){
            int x=nums[r];
            while(!q.isEmpty()&&nums[q.peekLast()]<=x){
                q.pollLast();
            }
            q.addLast(r);
            cnt+=nums[q.peekFirst()]-x;

            while(cnt>k){
                int out=nums[l];
                for(int i:g[l]){
                    if(i>r){
                        break;
                    }
                    cnt-=(out-nums[i])*(Math.min(posR[i],r+1)-i);
                }
                l++;
                if(!q.isEmpty()&&q.peekFirst()<l){
                    q.pollFirst();
                }
            }
            ans+=r-l+1;
        }
        return ans;
        }
    }
