package leetCode.dynamicProgramming.stateMachineDP.Boolean;
// 一次替换后的子序列
public class subSeqAfterOneReplace {
    public boolean canMakeSubsequence(String S, String T) {
        if(S.length() > T.length()) return false;
        char[] s= S.toCharArray();
        int n=s.length;
        int j0=0;// prefix s [0,j0-1] is a subsequence of t without replacement
        int j1=0;// prefix s [0,j1-1] is a subsequence of t with at most one replacement
        for(char c: T.toCharArray()){
            if(s[j1]==c){j1++;}
            j1=Math.max(j1,j0+1);
            if(s[j0]==c){j0++;}
            if(j1==n)return true;
        }
        return false;
    }
}
