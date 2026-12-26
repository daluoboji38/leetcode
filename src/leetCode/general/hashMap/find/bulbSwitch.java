package leetCode.general.hashMap.find;

import java.util.*;

// 切换打开灯泡
public class bulbSwitch {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       Map<Integer,Integer> cnt=new HashMap<>();
       for(int i:bulbs){
           cnt.merge(i,1,Integer::sum);
       }
       List<Integer> ans=new ArrayList<>();
       for(Map.Entry<Integer,Integer> e:cnt.entrySet()){
           if(e.getValue()%2>0){ans.add(e.getKey());}
       }
       Collections.sort(ans);
       return ans;
    }
}
