package leetCode.FenwickTree.arr;

import java.util.HashMap;
import java.util.Map;

// 子数组不同元素数目的平方和 II
public class cntSquareSumV2 {
    public int sumCounts(int[] nums) {
        final long MOD = 1_000_000_007;
        int n = nums.length;
        long[] cnt = new long[n + 1], tot = new long[n + 1];
        Map<Integer, Integer> last = new HashMap<>();
        long ans = 0;
        for (int r = 0; r < n; r++) {
            int p = last.getOrDefault(nums[r], -1);
            long c = 0, s = 0;
            for (int i = n - p - 1; i > 0; i -= i & -i) {
                c += cnt[i];
                s += tot[i];
            }
            // max(0, j - max(p, prev[j])) At this moment, how many left endpoints l are there such that j is the first occurrence of its value in the subarray nums[l..r-1]
            // j-p-max(0,prev[j]-p)
            // j from (p+1,r-1)
            // 1+2+...+r-1-p
            // N=(r-p)*(r-p-1)-(s-p*c)
            // delta=2N+r-p
            // = (r-p)*(r-p)-2(s-p*c)
            long gain = (long) (r - p) * (r - p) - 2 * (s - p * c);
            ans = (ans + (n - r) * gain) % MOD;
            for (int i = n - p; i <= n; i += i & -i) {
                cnt[i]++;
                tot[i] += p;
            }
            last.put(nums[r], r);
        }
        return (int) ans;
    }
}
