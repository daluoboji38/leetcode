package leetCode.BS_IE.Integer;
// 丑数 III
public class uglyNum3 {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcmAB=lcm(a,b);
        long lcmAC=lcm(a,c);
        long lcmBC=lcm(b,c);
        long lcmABC=lcm(lcmAB,c);
        long left=0;
        long right=Math.min((long)Math.min(Math.min(a,b),c)*n,2_000_000_000);
        while(left+1<right){
            long x=left+(right-left)/2;
            // inclusion exclusion
            if(x/a+x/b+x/c-x/lcmAB-x/lcmAC-x/lcmBC+x/lcmABC>=n){
                right=x;
            }else{
                left=x;
            }
        }
        return (int)right;
    }

    // least common multiple
    private long lcm(long a,long b){
        return a/gcd(a,b)*b;
    }

    private long gcd(long a,long b){
        while(a!=0){
            long tmp=a;
            a=b%a;
            b=tmp;
        }
        return b;
    }
}
