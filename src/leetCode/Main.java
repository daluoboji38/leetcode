package leetCode;

import leetCode.handwritten.forwardStar.Dijkstra.KatMostConsecutiveCharShortestPathV2;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

class Main {
     void main(String[] args) {
         KatMostConsecutiveCharShortestPathV2 ex = new KatMostConsecutiveCharShortestPathV2();
        // test ex = new test();


        int res = ex.shortestPath(1,new int[0][],"k",1);
        System.out.println(res);


    }
}
