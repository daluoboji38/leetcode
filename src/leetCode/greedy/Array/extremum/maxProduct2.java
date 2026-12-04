package leetCode.greedy.Array.extremum;

import java.util.Map;
import java.util.TreeMap;

// 购买最多物品数目 II
public class maxProduct2 {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int[] cntFactor=new int[n+1];
        int minPrice=Integer.MAX_VALUE;
        for(int[] p:items){
            cntFactor[p[0]]++;
            minPrice=Math.min(minPrice,p[1]);
        }

        int[] cntMulti=new int[n+1];
        Map<Integer,Long> sumCnt=new TreeMap<>();

        for(int[] p:items){
            int factor=p[0],price=p[1];
            if(price>=minPrice*2)continue;
            if(cntMulti[factor]==0){
                for(int j=factor;j<=n;j+=factor){
                    cntMulti[factor]+=cntFactor[j];
                }
            }
            int cnt=cntMulti[factor]-1;
            if(cnt>0)sumCnt.merge(price,(long)cnt,Long::sum);
        }

        int ans=0;
        for(Map.Entry<Integer,Long> e:sumCnt.entrySet()){
            int price=e.getKey();
            if(budget<price)break;
            int c=(int)Math.min(e.getValue(),budget/price);
            budget-=price*c;
            ans+=c*2;
        }
        return ans+budget/minPrice;
    }
}
