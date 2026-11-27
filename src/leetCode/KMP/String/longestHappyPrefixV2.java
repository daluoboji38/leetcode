package leetCode.KMP.String;
// 最长快乐前缀
public class longestHappyPrefixV2 {
    public String longestPrefix(String s) {
        int n=s.length();
        char[] arr=s.toCharArray();
        int[] maxLen=new int[n];
        for(int i=1,len=0;i<n;i++){
            while(len>0 && arr[i]!=arr[len]){len=maxLen[len-1];}
            if(arr[i]==arr[len]){len++;}
            maxLen[i]=len;
        }
        return s.substring(0,maxLen[n-1]);
    }
}
