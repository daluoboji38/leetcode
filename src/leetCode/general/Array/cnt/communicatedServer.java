package leetCode.general.Array.cnt;

// 统计参与通信的服务器
public class communicatedServer {
    public int countServers(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[] row=new int[m];
        int[] col=new int[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    row[i]++;
                    col[j]++;
                }
            }
        }
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1 && (row[i]>1 || col[j]>1)){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
