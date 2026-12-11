package leetCode.general.hashMap.simulate;

import java.util.HashMap;
import java.util.Map;

// 替换数组中的元素
public class replaceElements {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }
        for(int[] op : operations){
            int old = op[0];
            int newVal = op[1];
            int i=pos.remove(old);
            nums[i]=newVal;
            pos.put(newVal, i);
        }
        return nums;
    }
}
