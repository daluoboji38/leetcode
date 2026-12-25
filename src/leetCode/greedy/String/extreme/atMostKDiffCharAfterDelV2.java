package leetCode.greedy.String.extreme;
// 不同字符数量最多为 K 时的最少删除数
public class atMostKDiffCharAfterDelV2 {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for(int i=0;i<s.length();i++)cnt[s.charAt(i) - 'a']++;
        int[] diffCnt=new int[17];
        int diff=0;
        for(int c:cnt){
            if(c!=0){
                diffCnt[c]++;
                diff++;
            }
        }
        int remove=diff-k,ans=0;
        if(remove<=0)return ans;
        for(int i=1;i<17;i++){
            if(remove>=diffCnt[i]){
                ans+=i*diffCnt[i];
                remove-=diffCnt[i];
            }else{
                ans+=i*remove;
                break;
            }
        }
        return ans;
    }
}
