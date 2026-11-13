package leetCode.FT_DP_SW.extreme;

import java.util.Arrays;

//FT_DP_SW: fenwick tree and dynamic programming and sliding window
// 使 K 个子数组内元素相等的最少操作数
public class equalKSubArrElementV2 {
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;

        int[] values = nums.clone();
        Arrays.sort(values);
        int distinct = 0;
        for (int value : values) {
            if (distinct == 0 || value != values[distinct - 1]) {
                values[distinct++] = value;
            }
        }

        int[] counts = new int[distinct + 1];
        long[] sums = new long[distinct + 1];
        int[] ranks = new int[n];
        long[] cost = new long[n - x + 1];

        int[] maritovexi=nums;

        long total = 0;
        int highestBit = Integer.highestOneBit(distinct);

        for(int i=0;i<n;i++){
            int value=maritovexi[i];
            int rank=Arrays.binarySearch(values, 0,distinct,value)+1;
            ranks[i]=rank;
            update(counts,sums,rank,value,1);
            total+=value;

            if(i>=x){
                int oldValue=maritovexi[i-x];
                update(counts,sums,ranks[i-x],oldValue,-1);
                total-=oldValue;
            }

            if(i>=x-1){
                cost[i-x+1]=windowCost(counts,sums,values,x,total,highestBit);
            }
        }

        // slack: skippable times after selecting k windows
        int slack=n-k*x;
        long[] dp=new long[slack+1];

        for(int chosen=1;chosen<=k;chosen++){
            int base=(chosen-1)*x;
            long best=Long.MAX_VALUE;

            for(int gap=0;gap<=slack;gap++){
                long candidate=dp[gap]+cost[base+gap];
                if(candidate<best){best=candidate;}
                dp[gap]=best;
            }
        }
        return dp[slack];
    }

    private static void update(int[] counts,long[] sums,int index,int value,int delta){
        long sumDelta=(long) value*delta;
        for( int i=index;i<counts.length;i+=i&-i){
            counts[i]+=delta;
            sums[i]+=sumDelta;
        }
    }

    private static long windowCost(int[] counts,long[] sums,int[] values,int windowSize,long total,int highestBit){
        int targetRank=(windowSize+1)/2;
        int index=0;
        int leftCount=0;
        long leftSum=0;

        for(int step=highestBit;step!=0;step>>=1){
            int next=index+step;
            if(next<counts.length&&leftCount+counts[next]<targetRank){
                index=next;
                leftCount+=counts[next];
                leftSum+=sums[next];
            }
        }

        long median=values[index];
        long leftCost=median*leftCount-leftSum;
        long rightCost=total -leftSum-median*(windowSize-leftCount);
        return leftCost+rightCost;
    }
    }