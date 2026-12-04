package leetCode.topologicalSort.Arr;

import java.util.*;

// 项目管理
public class projectManagement {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<Integer>[] groupItems=new ArrayList[m+n];
        Arrays.setAll(groupItems,i->new ArrayList<>());
        for(int i=0;i<n;i++){
            int g=group[i];
            if(g<0)g=group[i]=m++;
            groupItems[g].add(i);
        }
        List<Integer>[] groupG=new ArrayList[m];
        Arrays.setAll(groupG,i->new ArrayList<>());
        int[] groupInDeg=new int[m];
        List<Integer>[] itemG=new ArrayList[n];
        Arrays.setAll(itemG,i->new ArrayList<>());
        int[] itemInDeg=new int[n];
        for(int x=0;x<n;x++){
            int gx=group[x];
            for(int y:beforeItems.get(x)){
                int gy=group[y];
                if(gx!=gy){
                    groupG[gy].add(gx);
                    groupInDeg[gx]++;
                }else{
                    itemG[y].add(x);
                    itemInDeg[x]++;
                }
            }
        }
        List<Integer> groupIds=new ArrayList<>(m);
        for(int i=0;i<m;i++){groupIds.add(i);}
        int[] groupOrder=topologicalSort(groupG,groupInDeg,groupIds);
        if(groupOrder==null)return new int[0];
        int[] ans=new int[n];
        int size=0;
        for(int i:groupOrder){
            int[] itemOrder=topologicalSort(itemG,itemInDeg,groupItems[i]);
            if(itemOrder==null)return new int[0];
            System.arraycopy(itemOrder,0,ans,size,itemOrder.length);
            size+=itemOrder.length;
        }
        return ans;
    }

    public int[] topologicalSort(List<Integer>[] g,int[] inDeg,List<Integer> subNodes){
        Queue<Integer> q=new ArrayDeque<>();
        for(int x:subNodes){
            if(inDeg[x]==0){q.offer(x);}
        }
        int[] topoOrder=new int[subNodes.size()];
        int size=0;
        while(!q.isEmpty()){
            int x=q.poll();
            topoOrder[size++]=x;
            for(int y:g[x]){
                inDeg[y]--;
                if(inDeg[y]==0){q.offer(y);}
            }
        }
        return size<subNodes.size()?null:topoOrder;
    }
}

