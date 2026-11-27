package leetCode.handwritten.forwardStar.Dijkstra;

// 最多 K 个连续相同字符的最短路径
public class KatMostConsecutiveCharShortestPathV2 {
    static long a[] = new long[200008]; // min heap & Adjacency list
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        long x1,x2,x3,x4;
        int g[] =new int[n];
        int i,j,s,t,m,len;
        byte l[]=labels.getBytes();
        for(i=n,j=100000;--i>=0;l[i]-=96);
        for(int[] e:edges){
            i=e[0];s=e[1];x1=e[2];
            t=l[i];t<<=16;x1<<=32;
            a[++j]=x1+t+i;a[++j]=g[s];g[s]=j;
        }
        // [63,0]
        // [,16] label t
        // [,32] weight x1
        for(i=n--,x1=l[n],x1<<=16,++k;--i>=0;l[i]=(byte)k);

        // handwritten heap
        for(a[1]=x1+n+2097152,len=1;len!=0;){//2097152: 1<<21
            for(x1=a[1],x2=a[len],i=1,j=2;j<len;j+=j){
                x3=a[j];x4=a[j+1];
                if(x3>x4){x3=x4;++j;}
                if(x2<=x3)break;
                a[i]=x3;i=j;
            }
            a[i]=x2;--len;// pop

            s=(int)x1;s>>=21; // s: continuous cnt
            t=(int)x1&2031616;// [20,16] label
            m=(int)x1&65535;// [15,0] serial number
            i=(int)x1&132120576;// [26,21]
            if(s>=l[m]) continue;
            l[m]=(byte)s;x1>>=32;
            if(m==0)return (int)x1;
            for(x1<<=32,j=g[m];j!=0;){// x1: weight
                x2=a[j-1];s=0;j=(int)a[j];
                m=(int)x2&2031616; // label
                x2&=-134152193l;n=(int)x2; // erase [26,16], n: serial number
                if(t==m)s=i;
                k=s+=2097152;k>>=21;//2097152: 1<<21
                if(k>=l[n]) continue;
                x2+=x1+s+m;

                for(s=m=++len;x2<a[s>>=1];a[m]=a[s],m=s);
                a[m]=x2;// push
            }
        }
        return -1;
    }
}
