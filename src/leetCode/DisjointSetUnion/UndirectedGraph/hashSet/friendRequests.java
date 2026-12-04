package leetCode.DisjointSetUnion.UndirectedGraph.hashSet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// 处理含限制条件的好友请求
public class friendRequests {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] fa=new int[n];
        Arrays.setAll(fa,i->i);
        int[] size=new int[n];
        Arrays.fill(size,1);

        Set<Integer>[] ban=new HashSet[n];
        Arrays.setAll(ban,_->new HashSet<>());
        for(int[] r:restrictions){
            int x=r[0];
            int y=r[1];
            ban[x].add(y);
            ban[y].add(x);
        }
        boolean[] ans=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int u=find(requests[i][0],fa);
            int v=find(requests[i][1],fa);
            if(u==v){
                ans[i]=true;
                continue;
            }
            if(ban[u].contains(v)){continue;}
            if(size[u]>size[v]){
                int tmp=u;
                u=v;
                v=tmp;
            }
            for(int x:ban[u]){
                ban[v].add(x);
                ban[x].remove(u);
                ban[x].add(v);
            }
            ban[u]=null;
            fa[u]=v;
            size[v]+=size[u];
            ans[i]=true;
        }
        return ans;
    }

    private int find(int x,int[] fa){
        if(fa[x]!=x)fa[x]=find(fa[x],fa);
        return fa[x];
    }
}
