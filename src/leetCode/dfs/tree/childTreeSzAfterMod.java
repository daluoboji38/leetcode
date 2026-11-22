package leetCode.dfs.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 修改后子树的大小
public class childTreeSzAfterMod {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<Integer>[] g=new ArrayList[n];
        Arrays.setAll(g, i->new ArrayList<>());
        for(int i=1;i<n;i++){
            g[parent[i]].add(i);
        }
        int[] sizes=new int[n];
        int[] ancestor=new int[26];
        Arrays.fill(ancestor,-1);
        des(0,g,s.toCharArray(),ancestor,sizes);
        return sizes;
    }

    private void des(int x,List<Integer>[] g,char[] s,int[] ancestor,int[] size){
        size[x]=1;
        int sx=s[x]-'a';
        int old=ancestor[sx];
        ancestor[sx]=x;
        for(int y:g[x]){
            des(y,g,s,ancestor,size);
            int anc=ancestor[s[y]-'a'];
            size[anc<0?x:anc]+=size[y];
        }
        ancestor[sx]=old;
    }
}
