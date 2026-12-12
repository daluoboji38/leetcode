package leetCode.general.Integer.extreme;

// 一次替换后的三元素最大乘积
public class maxProdAmongThree {
    public long maxProduct(int[] nums) {
        int mx=0,mx2=0;
        for(int num:nums) {
            num = Math.abs(num);
            if (num > mx) {
                mx2 = mx;
                mx = num;
            } else if (num > mx2) {
                mx2 = num;
            }
        }
        return (long)mx*mx2*100000;
    }
}
