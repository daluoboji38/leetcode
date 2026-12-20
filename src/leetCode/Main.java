package leetCode;

import leetCode.monotonicStack.Arr.ArrRangeSum;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

class Main {
     void main(String[] args) {
         ArrRangeSum ex = new ArrRangeSum();
        // test ex = new test();


        long res = ex.subArrayRanges(new int[]{2,1,1,3});
        System.out.println(res);
    }
}
