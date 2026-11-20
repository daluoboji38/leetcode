package leetCode.general.String.transfer;

// 计算字符串的数字和
public class digitSumByK {
    public String digitSum(String s, int k) {
        int cnt = 0;
        while(s.length()>k){
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length();i++){
                cnt+=s.charAt(i)-'0';
                if((i+1)%k==0){
                    sb.append(cnt);
                    cnt = 0;
                }
            }
            if(s.length()%k!=0){
                sb.append(cnt);
                cnt = 0;
            }
            s= sb.toString();
        }
        return s;
    }
}
