package leetCode.general.hashMap.enumerate;

import java.util.HashSet;
import java.util.Set;

// 灯泡开关 Ⅱ
public class bulbSwitch2 {
    public int flipLights(int n, int presses) {
        int mask=(1<<Math.min(6,n))-1;
        int[] flips={0b111111&mask,0b101010&mask,0b010101&mask,0b001001&mask};
        Set<Integer> st=new HashSet<>();
        for(int i=0;i<(1<<flips.length);i++){
            int k=Integer.bitCount(i);// k switchs were pressed odd times
            if(k<=presses&&(presses-k)%2==0){
                int state=0;
                for(int j=0;j<flips.length;j++){
                    if((i>>j&1)>0)state^=flips[j];
                }
                st.add(state);
            }
        }
        return st.size();
    }
}
