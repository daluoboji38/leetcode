package leetCode.EulerTrail.Directed;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 合法重新排列数对
public class validRearrange {
    private int[][] ans;
    private int size=0;
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<int[]>> g=new HashMap<>();
        Map<Integer, Integer> inDeg=new HashMap<>();
        for(int i=0;i<pairs.length;i++){
            int x=pairs[i][0];
            int y=pairs[i][1];
            g.computeIfAbsent(x, _ -> new ArrayList<>()).add(new int[]{y,i});
            inDeg.merge(y, 1, Integer::sum);
        }
        int start=0;
        for(Map.Entry<Integer, List<int[]>> e:g.entrySet()){
            int i=e.getKey();
            List<int[]> to=e.getValue();
            if(to.size()==inDeg.getOrDefault(i,0)+1){
                start=i;
                break;
            }
            start=i;
        }
        ans=new int[pairs.length][];
        dfs(start, g, pairs);
        reverse(ans);
        return ans;
    }

    private void dfs(int x, Map<Integer, List<int[]>> g,int[][] pairs) {
        List<int[]> to=g.get(x);
        while(to!=null&& !to.isEmpty()){
            int[] edge=to.removeLast();
            int y=edge[0];
            int i=edge[1];
            dfs(y, g, pairs);
            ans[size++]=pairs[i];
        }
    }

    private void reverse(int[][] a){
        for(int i=0,j=a.length-1;i<j;i++,j--){
            int[] t=a[i];
            a[i]=a[j];
            a[j]=t;
        }
    }
}
