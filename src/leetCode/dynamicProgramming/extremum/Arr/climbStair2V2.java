package leetCode.dynamicProgramming.extremum.Arr;

// 爬楼梯 II
public class climbStair2V2 {
    public int climbStairs(int n, int[] costs) {
        int f0=0;
        int f1=0;
        int f2=0;
        for(int i=0;i< costs.length;i++){
            int f3=Math.min(Math.min(f0+costs[i]+9,f1+costs[i]+4),f2+costs[i]+1);
            f0=f1;
            f1=f2;
            f2=f3;
        }
        return f2;
    }
}
