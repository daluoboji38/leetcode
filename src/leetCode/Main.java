package leetCode;

import leetCode.handwritten.forwardStar.Dijkstra.KatMostConsecutiveCharShortestPathV2;
import leetCode.topologicalSort.Arr.coursesTable2V2;

import java.util.Arrays;


// % 是求余运算符，而 / 才是求商运算符

// Integer.MIN_VALUE: -2147483648
// Integer.MAX_VALUE: 2,147,483,647

// ASCII A-Z: 65-90
// ASCII a-z: 97-122
// ASCII 0-9: 48-57

class Main {
     void main(String[] args) {
         coursesTable2V2 ex = new coursesTable2V2();
        // test ex = new test();


        int[] res = ex.findOrder(2,new int[][]{{1,0}});
        System.out.println(Arrays.toString(res));


    }
}
