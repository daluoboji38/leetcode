package leetCode.FenwickTree.forwardStar_dfsTimestamp;
// 查询树上回文路径

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class searchPalindromeOnTreeV2 {
    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        int[] head=new int[n];
        Arrays.fill(head,-1);
        int[] to=new int[2*(n-1)];
        int[] next=new int[to.length];
        int edgeCount=0;
        for(int[] edge:edges){
            to[edgeCount]=edge[1];
            next[edgeCount]=head[edge[0]];
            head[edge[0]]=edgeCount++;
            to[edgeCount]=edge[0];
            next[edgeCount]=head[edge[1]];
            head[edge[1]]=edgeCount++;
        }

        char[] letters=s.toCharArray();
        int levels=1;
        while((1<<levels)<=n)levels++;
        int[][] up=new int[levels][n];
        int[] depth=new int[n];
        int[] tin=new int[n];
        int[] size=new int[n];
        int[] base=new int[n];
        int[] order=new int[n];
        int[] stack=new int[n];
        int pending=0;
        int visited=0;
        stack[pending++]=0;
        base[0]=1<<(letters[0]-'a');

        while(pending>0){
            int u=stack[--pending];
            tin[u]=visited;
            order[visited++]=u;
            for(int e=head[u];e!=-1;e=next[e]){
                int v=to[e];
                if(v==up[0][u])continue;
                up[0][v]=u;
                depth[v]=depth[u]+1;
                base[v]=base[u]^(1<<(letters[v]-'a'));
                stack[pending++]=v;
            }
        }
        Arrays.fill(size,1);
        for(int i=n-1;i>0;i--){
            int u=order[i];
            size[up[0][u]]+=size[u];
        }
        for(int k=1;k<levels;k++){
            for(int u=0;u<n;u++){
                up[k][u]=up[k-1][up[k-1][u]];
            }
        }

        int[] bit=new int[n+1];
        List<Boolean> ans=new ArrayList<Boolean>();
        for(String query:queries){
            int firstSpace=query.indexOf(' ');
            int secondSpace=query.indexOf(' ',firstSpace+1);
            int u=parseNode(query,firstSpace+1,secondSpace);
            if(query.charAt(0)=='u'){
                char c=query.charAt(secondSpace+1);
                int delta=(1<<(letters[u]-'a'))^(1<<(c-'a'));
                letters[u]=c;
                add(bit,tin[u]+1,delta);
                add(bit,tin[u]+size[u]+1,delta);
            }else{
                int v=parseNode(query,secondSpace+1,query.length());
                int w=lca(u,v,depth,up);
                int mask=base[u]^prefix(bit,tin[u]+1)^base[v]^prefix(bit,tin[v]+1)^(1<<(letters[w]-'a'));
                ans.add((mask&(mask-1))==0);// In the binary representation of the mask, the number of '1's is less than or equal to 1.
            }
        }
        return ans;
    }

    private int lca(int u,int v,int[] depth,int[][] up){
        if(depth[u]<depth[v]){
            int temp=u;
            u=v;
            v=temp;
        }
        int d=depth[u]-depth[v];
        for(int k=0;d!=0;k++,d>>>=1){
            if((d&1)!=0){// check low bit is 0 or not
                u=up[k][u];
            }
        }
        if(u==v)return u;
        for(int k=up.length-1;k>=0;k--){
            if(up[k][u]!=up[k][v]){
                u=up[k][u];
                v=up[k][v];
            }
        }
        return up[0][u];
    }

    private void add(int[] bit,int idx,int delta){
        for(int i=idx;i<bit.length;i+=i&-i){
            bit[i]^=delta;
        }
    }

    private int prefix(int[] bit,int idx){
        int mask=0;
        for(int i=idx;i>0;i-=i&-i){mask^=bit[i];}
        return mask;
    }

    private int parseNode(String text,int start, int end){
        int value=0;
        for(int i=start;i<end;i++){
            value=value*10+text.charAt(i)-'0';
        }
        return value;
    }
}
