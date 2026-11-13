package leetCode;

import leetCode.FT_DP_SW.extreme.equalKSubArrElementV2;
import leetCode.FenwickTree.dfsTimestamp.weightedTreeShortestPath;
import leetCode.dfs.TDArr.islandDivByK;
import leetCode.dynamicProgramming.extremum.Arr.climbStair2;

import java.util.Arrays;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

class Main {
     void main(String[] args) {
         climbStair2 ex = new climbStair2();
        // test ex = new test();


        int res = ex.climbStairs(4,new int[]{1,2,3,4});
        System.out.println(res);


    }
}
