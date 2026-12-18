package leetCode.dynamicProgramming.stateMachineDP.Arr;
// 买卖股票的最佳时机3
public class stockOperation3 {
    public int maxProfit(int[] prices) {
       final int k=2;
       int[][] f=new int[k+2][2];
       for(int j=1;j<=k+1;j++){f[j][1]=Integer.MIN_VALUE/2;}
       f[0][0]=Integer.MIN_VALUE/2;
       for(int p:prices){
           for(int j=k+1;j>0;j--){
               f[j][0]=Math.max(f[j][0],f[j][1]+p);
               f[j][1]=Math.max(f[j][1],f[j-1][0]-p);
           }
       }
       return f[k+1][0];
    }
}
