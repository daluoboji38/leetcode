package leetCode.general.String.transfer;

// 将所有数字用字符替换
public class replaceDigit {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        for(int i=1;i<c.length;i+=2){
            c[i]=(char)(c[i]-'0'+c[i-1]);
        }
        return new String(c);
    }
}
