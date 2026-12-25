package leetCode.dfs.String;
// 同源字符串检测
public class homologousStrDetect{
    private static final int BIAS=999;
    public boolean possiblyEquals(String s1, String s2) {
        char[] a=s1.toCharArray();
        char[] b=s2.toCharArray();
        boolean[][][] vis=new boolean[a.length+1][b.length+1][BIAS*2+1];
        return dfs(0,0,0,a,b,vis);
    }

    private boolean dfs(int i,int j,int d,char[] s1,char[] s2,boolean[][][] vis) {
        if(i==s1.length&&j==s2.length)return d==0;
        if(vis[i][j][d+BIAS])return false;
        vis[i][j][d+BIAS]=true;
        if(i<s1.length&&Character.isDigit(s1[i])){
            int x=0;
            for(int k=i;k<s1.length&&Character.isDigit(s1[k]);k++){
                x=x*10+s1[k]-'0';
                if(dfs(k+1,j,d+x,s1,s2,vis))return true;
            }
            return  false;
        }

        if(j<s2.length&&Character.isDigit(s2[j])){
            int x=0;
            for(int k=j;k<s2.length&&Character.isDigit(s2[k]);k++){
                x=x*10+s2[k]-'0';
                if(dfs(i,k+1,d-x,s1,s2,vis))return true;
            }
            return  false;
        }

        if(d<0)return i<s1.length&&dfs(i+1,j,d+1,s1,s2,vis);
        if(d>0)return j<s2.length&&dfs(i,j+1,d-1,s1,s2,vis);
        return i<s1.length&&j<s2.length&&s1[i]==s2[j]&&dfs(i+1,j+1,0,s1,s2,vis);
    }
}
