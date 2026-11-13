package leetCode.dynamicProgramming.fullBag;

// 采购的最小花费
public class purchaseMinCost {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        if(costBoth>cost1+cost2){
            return (long)cost1*need1+(long)cost2*need2;
        }else{
            return need1>need2?(long)costBoth*need2+(long)Math.min(cost1,costBoth)*(need1-need2):
                    (long)costBoth*need1+(long)Math.min(cost2,costBoth)*(need2-need1);
        }
    }
}
