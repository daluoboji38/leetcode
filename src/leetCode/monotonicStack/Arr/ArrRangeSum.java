package leetCode.monotonicStack.Arr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 子数组范围和
public class ArrRangeSum {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        ans = solve(nums);
        for(int i=0;i<nums.length;i++)nums[i]=-nums[i];
        ans += solve(nums);
        return ans;
    }

    long solve(int[] nums) {
        int n = nums.length;
        long ans = 0;
        int[] left=new int[n];
        int[] right=new int[n];
        Arrays.fill(right,n);
        List<Integer> stack = new ArrayList<>();
        stack.add(-1);
        for(int i=0;i<n;i++){
            int v=nums[i];
            while (stack.size()>1 && nums[stack.getLast()]<=v){
                right[stack.getLast()]=i;
                stack.removeLast();
            }
            left[i]=stack.getLast();
            stack.add(i);
        }
        for(int i=0;i<n;i++){
            ans+= (long) (i - left[i]) *(right[i]-i)*nums[i];
        }
        return ans;
    }
}
