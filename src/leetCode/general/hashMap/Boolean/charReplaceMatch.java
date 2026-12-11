package leetCode.general.hashMap.Boolean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import static java.lang.IO.print;

// 替换字符后匹配
public class charReplaceMatch {
    public boolean matchReplacement(String S, String Sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map=new HashMap<>();
        for(char[] entry:mappings){
            map.computeIfAbsent(entry[1],k->new HashSet<>()).add(entry[0]);
        }
        int idx=0;
        int last=0;
        char[] s=S.toCharArray();
        char[] sub=Sub.toCharArray();
        for(int i=0;i< s.length;i++){
            char c=s[i];
            if(idx==sub.length){
                return true;
            }else if(c==sub[idx]){
                idx++;
                continue;
            }
            HashSet<Character> set=map.get(c);
            if(set!=null&&set.contains(sub[idx])){
                idx++;
            }else{
                i=last;
                idx=0;
                last++;
            }
        }
        return idx==sub.length;
    }
}
