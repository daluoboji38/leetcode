package leetCode.general.Array.caculate;

import java.util.ArrayList;
import java.util.Arrays;

// 最后 K 个数的乘积
public class lastKProduct {
    ArrayList<Integer> prod=new ArrayList<>();
    public lastKProduct() {
        prod.add(1);
    }

    public void add(int num) {
        if(num!=0){
            prod.add(prod.getLast()*num);
        }else{
            prod.clear();
            prod.add(1);
        }
    }

    public int getProduct(int k) {
        if(k>=prod.size()){
            return 0;
        }
        return prod.getLast()/prod.get(prod.size()-1-k);
    }
}
