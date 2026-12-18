package leetCode;

import leetCode.convexHullAndrew.Arr.MinMediProdTime;
import leetCode.dynamicProgramming.stateMachineDP.Arr.replaceOneToNonDecreasing;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

class Main {
     void main(String[] args) {
         MinMediProdTime ex = new MinMediProdTime();
        // test ex = new test();


        long res = ex.minTime(new int[]{1,5,2,4},new int[]{5,1,4,2});
        System.out.println(res);


    }
}
