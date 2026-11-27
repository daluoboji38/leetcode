package leetCode.RabinKarp.String;

// 最长快乐前缀
public class longestHappyPrefix {
    public String longestPrefix(String s) {
        int n = s.length();
        long prefix=0,suffix=0;
        long base=31,mod=1_000_000_007,mul=1;
        int happy=0;
        for(int i=1;i<n;i++){
            prefix=(prefix*base+(s.charAt(i-1)-'a'))%mod;
            suffix=(suffix+(s.charAt(n-i)-'a')*mul)%mod;
            if(prefix==suffix){happy=i;}
            mul=mul*base%mod;
        }
        return s.substring(0,happy);
    }
}
