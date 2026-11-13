package leetCode.DP_SW.extreme;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

// 使 K 个子数组内元素相等的最少操作数
class LazyHeap extends PriorityQueue<Integer>{
    private final Map<Integer,Integer> removeCnt=new HashMap<>();
    private int size=0;
    private long sum=0;

    public LazyHeap(Comparator<Integer> comparator){
        super(comparator);
    }

    public int size(){
        return size;
    }

    public long sum(){
        return sum;
    }

    public void remove(int x){
        removeCnt.merge(x,1,Integer::sum);
        size--;
        sum-=x;
    }

    private void applyRemove(){
        while(removeCnt.getOrDefault(peek(),0)>0){
            removeCnt.merge(poll(),-1,Integer::sum);
        }
    }

    public int top(){
        applyRemove();
        return peek();
    }

    public int pop(){
        applyRemove();
        size--;
        sum-=peek();
        return poll();
    }

    public void push(int x){
        int c=removeCnt.getOrDefault(x,0);
        if(c>0){
            removeCnt.put(x,c-1);
        }else{
            offer(x);
        }
        size++;
        sum+=x;
    }

    public int pushPop(int x){
        applyRemove();
        sum+=x;
        offer(x);
        sum-=peek();
        return poll();
    }
}

class equalKSubArrElement {
    public long minOperations(int[] nums, int x, int k) {
        int n=nums.length;
        long[] dis=medianSlidingWindow(nums,x);
        long[] f=new long[n+1];
        long[] g=new long[n+1];// rotating arr
        // f[i][j] denotes the minimum number of operations to select i subarrays of length x within the index interval [0,j-1]
        for(int i=1;i<=k;i++){
            g[i*x-1]=Long.MAX_VALUE;
            for(int j=i*x;j<=n-(k-i)*x;j++){
                g[j]=Math.min(g[j-1],f[j-x]+dis[j-x]);
            }
            long[] tmp=f;
            f=g;
            g=tmp;
        }
        return f[n];
    }

    private long[] medianSlidingWindow(int[] nums,int k){
        int n=nums.length;
        long[] ans=new long[n-k+1];
        LazyHeap left=new LazyHeap((a,b)->Integer.compare(b,a));// max heap
        LazyHeap right=new LazyHeap(Integer::compare);// min heap

        for(int i=0;i<n;i++){
            int in=nums[i];
            if(left.size()==right.size()){
                left.push(right.pushPop(in));
            }else{
                right.push(left.pushPop(in));
            }

            int l=i+1-k;
            if(l<0)continue;

            long v=left.top();
            long s1=v*left.size()-left.sum();
            long s2=right.sum()-v*right.size();
            ans[l]=s1+s2;

            int out=nums[l];
            if(out<=left.top()){
                left.remove(out);
                if(left.size()<right.size()){
                    left.push(right.pop());
                }
            }else{
                right.remove(out);
                if(left.size()>right.size()+1){
                    right.push(left.pop());
                }
            }
        }
        return ans;
    }
}

