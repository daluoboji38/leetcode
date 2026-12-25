package leetCode.greedy.String.extreme;

import java.util.Arrays;

// 不同字符数量最多为 K 时的最少删除数
public class atMostKDiffCharAfterDel {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for(char c:s.toCharArray()){
            cnt[c-'a']++;
        }
        Arrays.sort(cnt);
        int ans = 0;
        for(int i=0;i<26-k;i++){ans+=cnt[i];}
        return ans;
    }
}
