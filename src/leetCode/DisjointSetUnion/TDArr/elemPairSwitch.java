package leetCode.DisjointSetUnion.TDArr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 交换字符串中的元素
public class elemPairSwitch {
    public String smallestStringWithSwaps(String S, List<List<Integer>> pairs) {
        char[] s=S.toCharArray();
        int n=s.length;
        int[] fa=new int[n];
        Arrays.setAll(fa,i->i);

        for(List<Integer> p:pairs){
            int x=find(p.get(0),fa);
            int y=find(p.get(1),fa);
            fa[x]=y;
        }
        List<Integer>[] idxGroup=new ArrayList[n];
        Arrays.setAll(idxGroup,i->new ArrayList<>());
        for(int i=0;i<n;i++){
            int rt=find(i,fa);
            idxGroup[rt].add(i);
        }
        for(List<Integer> idx:idxGroup){
            int m=idx.size();
            char[] t=new char[m];
            for(int i=0;i<m;i++){t[i]=s[idx.get(i)];}
            Arrays.sort(t);
            for(int i=0;i<m;i++){s[idx.get(i)]=t[i];}
        }
        return new String(s);
    }

    private int find(int x,int[] fa){
        if(fa[x]!=x){
            fa[x]=find(fa[x],fa);
        }
        return fa[x];
    }
}
