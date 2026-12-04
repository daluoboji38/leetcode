package leetCode.topologicalSort.Arr;

import java.util.ArrayList;
import java.util.List;

// 课程表 II
public class coursesTable2V2 {
    int[] vis;
    List<List<Integer>> edges;
    boolean valid=true;
    int[] stack;
    int idx;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if(numCourses==1) return new int[]{0};
        vis = new int[numCourses];
        stack = new int[numCourses];
        edges=new ArrayList<List<Integer>>();
        idx=numCourses;
        for(int i=0;i<numCourses;i++){edges.add(new ArrayList<>());}
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][1],v=prerequisites[i][0];
            edges.get(u).add(v);
        }
        for(int i=0;i<numCourses&valid;i++){
            if(vis[i]==0){dfs(i);}
        }
        return valid?stack:new int[0];
    }

    private void dfs(int i){
        vis[i]=1;
        for(int v:edges.get(i)){
            if(vis[v]==0){
                dfs(v);
                if(!valid)return;
            }else if(vis[v]==1){
                valid=false;
                return;
            }
        }
        vis[i]=2;
        stack[--idx]=i;
    }
}
