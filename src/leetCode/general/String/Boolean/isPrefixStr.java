package leetCode.general.String.Boolean;

public class isPrefixStr {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb=new StringBuilder();
        int len;
        for(String word:words){
            sb.append(word);
            len=sb.length();
            if(len==s.length()&&sb.toString().equals(s)){
                return true;
            }else if(len>s.length()){
                return false;
            }
        }
        return false;
    }
}
