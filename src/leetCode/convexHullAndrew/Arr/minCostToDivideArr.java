package leetCode.convexHullAndrew.Arr;

import java.util.ArrayList;
import java.util.List;

//将数组分割为子数组的最小代价
public class minCostToDivideArr {
    private record Vec(long x,long y){
        Vec sub(Vec b){
            return new Vec(x-b.x,y-b.y);
        }

        long det(Vec b){
            return x*b.y-y*b.x;
        }

        long dot(Vec b){
            return x*b.x+y*b.y;
        }
    }

    /*(sumNum[r+1]+k*i)*(sumCost[r+1]-sumCost[l])
    = sumNum[r+1]*(sumCost[r+1]-sumCost[l])+k*i*(sumCost[r+1]-sumCost[l])
    = sumNum[r+1]*(sumCost[r+1]-sumCost[l])+k*(sumCost[n]-sumCost[l])
    define f[i+1] represent the min cost after dividing [0,i]
    enum j from [0,i] f[j] represent the min cost after dividing [0,j-1]
    f[i+1]=min(f[j](0 to i))+sumNum[i+1]*(sumCost[i+1]-sumCost[j])+k*(sumCost[n]-sumCost[j])
    = sumNum[i+1]*sumCost[i+1]+k*sumCost[n]+min(f[j](0 to i))-(sumNum[i+1]+k)*s[j]
    for min(f[j](0 to i))-(sumNum[i+1]+k)*s[j]
    vec v=(sumCost[j],f[j])
    vec p=(-sumNum[i+1]-k,1)    */
    public long minimumCost(int[] nums, int[] cost, int k) {
        int totalCost=0;
        for(int c:cost){totalCost+=c;}
        List<Vec>q=new ArrayList<>();
        q.add(new Vec(0,0));
        int sumNum=0;
        int sumCost=0;
        int j=0;

        for(int i=0;i<nums.length;i++){
            sumNum+=nums[i];
            sumCost+=cost[i];

            Vec p =new Vec(-sumNum-k,1);
            while(j+1<q.size()&&p.dot(q.get(j))>=p.dot(q.get(j+1))){j++;}

            p=new Vec(sumCost,p.dot(q.get(j))+(long)sumNum*sumCost+k*totalCost);
            while(q.size()-j>1&&q.getLast().sub(q.get(q.size()-2)).det(p.sub(q.getLast()))<=0)q.removeLast();
            q.add(p);
        }
        return q.getLast().y;
    }
}
