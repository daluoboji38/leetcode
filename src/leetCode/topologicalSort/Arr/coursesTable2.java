package leetCode.topologicalSort.Arr;

import java.util.*;

// 课程表 II
public class coursesTable2 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] g=new ArrayList[numCourses];
        Arrays.setAll(g, i->new ArrayList<>());
        int[] inDeg=new int[numCourses];
        for(int[] pre:prerequisites){
            int a=pre[0];
            int b=pre[1];
            g[b].add(a);
            inDeg[a]++;
        }
        Queue<Integer> q=new ArrayDeque<>();
        for(int i=0;i<numCourses;i++){
            if(inDeg[i]==0){
                q.offer(i);
            }
        }
        int[] topoOrder=new int[numCourses];
        int size=0;
        while(!q.isEmpty()){
            int x=q.poll();
            topoOrder[size++]=x;
            for(int y:g[x]){
                inDeg[y]--;
                if(inDeg[y]==0){q.offer(y);}
            }
        }
        return size<numCourses?new int[0]:topoOrder;
    }
}
