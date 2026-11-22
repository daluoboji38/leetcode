package leetCode.general.String.transfer;

// 计算字符串的数字和
public class digitSumByKV2 {
    public String digitSum(String s, int k) {
        if(s.length()<=k){
            return s;
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();){
            int sum=0;
            for(int j=0;j<k&&j+i<s.length();j++){
                sum+=s.charAt(j+i)-'0';
            }
            i+=k;
            sb.append(sum);
        }
        return digitSum(sb.toString(),k);
    }
}
