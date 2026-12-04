package leetCode.general.Array.caculate;

import java.util.HashMap;

// 每隔 n 个顾客打折
public class discountOnNCust {
    int cnt,f,d;
    HashMap<Integer,Integer> map=new HashMap<>();
    public discountOnNCust(int n, int discount, int[] products, int[] prices) {
        cnt=0;
        f=n;
        d=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        int ans=0;
        for(int i=0;i<product.length;i++){
            ans+=map.get(product[i])*amount[i];
        }
        return cnt%f==0?(double)ans*(100-d)/100:(double)ans;
    }
}
