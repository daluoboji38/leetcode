package leetCode.general.TDArray.Find;

import java.util.ArrayList;
import java.util.List;

// 找到所有的农场组
public class findFarms {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==0||j>0&&land[i][j-1]>0||i>0&&land[i-1][j]>0){continue;}
                int r=i;
                while(r+1<m&&land[r+1][j]>0){r++;}
                int c=j;
                while(c+1<n&&land[i][c+1]>0){c++;}
                ans.add(new int[]{i,j,r,c});
            }
        }
        return ans.toArray(int[][]::new);
    }
}
