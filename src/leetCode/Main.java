package leetCode;

import leetCode.convexHullAndrew.Arr.MinMediProdTime;
import leetCode.dynamicProgramming.stateMachineDP.Arr.replaceOneToNonDecreasing;
import leetCode.general.hashMap.enumerate.bulbSwitch2;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

// Arrays.sort(a,(p,q)->p.r-q.r); ascending

class Main {
     void main(String[] args) {
         bulbSwitch2 ex = new bulbSwitch2();
        // test ex = new test();


        long res = ex.flipLights(2,1);
        System.out.println(res);


    }
}
