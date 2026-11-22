package leetCode.slidingWindow.treemap;

import java.util.List;
import java.util.TreeMap;

// 最小正和子数组
public class minPositiveSubArrSum {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        Integer[] a=nums.toArray(Integer[]::new);
        int ans=Integer.MAX_VALUE;
        int n=a.length;
        int[] s=new int[n+1];
        TreeMap<Integer,Integer> cnt=new TreeMap<>();
        for(int j=1;j<=n;j++){
            s[j]=s[j-1]+a[j-1];
            if(j<l)continue;
            cnt.merge(s[j-l],1,Integer::sum);
            Integer lower=cnt.lowerKey(s[j]);
            if(lower!=null)ans=Math.min(ans,s[j]-lower);
            if(j>=r){
                int v=s[j-r];
                int c=cnt.get(v);
                if(c==1){
                    cnt.remove(v);
                }else{
                    cnt.put(v,c-1);
                }
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}
