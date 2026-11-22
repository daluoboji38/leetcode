package leetCode.general.String.cnt;

// 使二进制字符串变美丽的最少修改次数
public class toBeautybinary {
    public int minChanges(String s) {
        int ans=0;
        for(int i=0;i<s.length()-1;i+=2){
            if(s.charAt(i)!=s.charAt(i+1)){
                ans++;
            }
        }
        return ans;
    }
}
