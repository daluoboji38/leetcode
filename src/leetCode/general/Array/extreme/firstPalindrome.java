package leetCode.general.Array.extreme;

// 双端字符匹配
public class firstPalindrome {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int idx=0;
        while(2*idx<=n-1){
            if(s.charAt(idx)==s.charAt(n-idx-1)){return idx;}
            idx++;
        }
        return -1;
    }
}
