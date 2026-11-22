package leetCode.general.String.Boolean;

public class ABeforeB {
    public boolean checkString(String s) {
        boolean f=false;
        for(int i=0;i<s.length();i++)
            if(!f){
                if(s.charAt(i)=='b')f=true;
            }else{
                if(s.charAt(i)=='a')return false;
            }
        return true;
    }
}
