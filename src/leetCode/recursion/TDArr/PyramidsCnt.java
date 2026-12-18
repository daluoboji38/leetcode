package leetCode.recursion.TDArr;

// 统计农场中肥沃金字塔的数目
public class PyramidsCnt {
    public int countPyramids(int[][] grid) {
        int ans=solve(grid);
        reverse(grid);
        ans += solve(grid);
        return ans;
    }

    private int solve(int[][] grid) {
        int n = grid[0].length;
        int[] f=new int[n+2];
        int ans=0;
        for(int[] row:grid){
            int pre=0;// f[j] from last raw
            for(int j=0;j<n;j++){
                if(row[j]>0){
                    int tmp=f[j+1];
                    f[j+1]=Math.min(Math.min(pre,f[j+1]),f[j+2])+1;
                    ans+=f[j+1]-1;
                    pre=tmp;
                }else{
                    pre=f[j+1];
                    f[j+1]=0;
                }
            }
        }
        return ans;
    }

    private void reverse(int[][] a){
        for(int i=0,j=a.length-1;i<j;i++,j--){
            int[] tmp=a[i];
            a[i]=a[j];
            a[j]=tmp;
        }
    }

}
