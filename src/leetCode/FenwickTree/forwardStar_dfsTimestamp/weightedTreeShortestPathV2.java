package leetCode.FenwickTree.forwardStar_dfsTimestamp;

//带权树中的最短路径
public class weightedTreeShortestPathV2 {
    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        int m=edges.length;
        // forward star
        int[] head=new int[n+1];
        int[] to=new int[2*m];
        int[] wt=new int[2*m];
        int[] nxt=new int[2*m];
        for(int i=1;i<=n;i++)head[i]=-1;
        int ec=0;
        for(int[] e:edges){
            to[ec]=e[1];
            wt[ec]=e[2];
            nxt[ec]=head[e[0]];
            head[e[0]]=ec++;
            to[ec]=e[0];
            wt[ec]=e[2];
            nxt[ec]=head[e[1]];
            head[e[1]]=ec++;
        }
        long[] dist=new long[n+1];
        long[] pw=new long[n+1];// pw[u]: weight between u and parent
        int[] par=new int[n+1];
        int[] tin=new int[n+1];
        int[] sz=new int[n+1];
        int[] pre=new int[n+1];
        int[] stack=new int[n+1];
        int top=0;
        int timer=0;
        stack[top++]=1;
        while(top>0){
            int u=stack[--top];
            pre[++timer]=u;
            tin[u]=timer;
            sz[u]=1;
            for(int e=head[u];e!=-1;e=nxt[e]){
                int v=to[e];
                if(v==par[u])continue;
                par[v]=u;
                pw[v]=wt[e];
                dist[v]=dist[u]+wt[e];
                stack[top++]=v;
            }
        }
        for(int i=n;i>1;i--)sz[par[pre[i]]]+=sz[pre[i]];
        long[] bit=new long[n+2];
        int[] res=new int[queries.length];
        int k=0;
        for(int[] q:queries){
            if(q[0]==1){
                int c=par[q[1]]==q[2]?q[1]:q[2]; // c: child
                long d=q[3]-pw[c];
                pw[c]=q[3];
                add(bit,tin[c],d);
                add(bit,tin[c]+sz[c],-d);
            }else{
                res[k++]=(int)(dist[q[1]]+sum(bit,tin[q[1]]));
            }
        }
        int[] ans=new int[k];
        for(int i=0;i<k;i++)ans[i]=res[i];
        return ans;
    }

    private void add(long[] bit,int i,long v){
        for(;i<bit.length;i+=i&-i)bit[i]+=v;
    }

    private long sum(long[] bit,int i){
        long s=0;
        for(;i>0;i-=i&-i)s+=bit[i];
        return s;
    }
}
