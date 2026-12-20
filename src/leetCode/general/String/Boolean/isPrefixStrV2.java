package leetCode.general.String.Boolean;

public class isPrefixStrV2 {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int left=0;
        int right=0;
        for(String word:words){
           right=left+word.length();
           if(right>n||!s.substring(left,right).equals(word))return false;
           if (right==n)return true;
           left=right;
        }
        return false;
    }
}
