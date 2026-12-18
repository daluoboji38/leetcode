package leetCode.convexHullAndrew.Arr;

import java.util.ArrayList;
import java.util.List;

// 酿造药水需要的最少总时间
public class MinMediProdTime {
    // start[j]=stat[j-1]+max(0 to n-1){(mana[j-1]-mana[j])*s[j]+mana[j-1]*skill[i]}
    // vec v=(s[i],skill[i]) s[i] is the prefix sum of skill[i-1]
    // vec p=(mana[j-1]-mana[j],mana[j-1])
    private record Vec(int x, int y) {
        Vec sub(Vec b) {
            return new Vec(x - b.x, y - b.y);
        }

        // cross product, turn left if>0, turn right if<0, parallel if=0
        long det(Vec b) {
            return (long) x * b.y - (long) y * b.x;
        }

        // dot product. Vector a's projection on vector b multiplied by the magnitude of vector b
        long dot(Vec b) {
            return (long) x * b.x + (long) y * b.y;
        }
    }

    private List<Vec> convexHull(Vec[] points) {
        List<Vec> q = new ArrayList<>();
        for (Vec p : points) {
            // A: the second-to-last point in stack, B: the last point in stack, c: p
            // .det: A->B * B->C
            while (q.size() > 1 && q.getLast().sub(q.get(q.size() - 2)).det(p.sub(q.getLast())) >= 0) {
                q.removeLast();
            }
            q.add(p);
        }
        return q;
    }

    public long minTime(int[] skill, int[] mana) {
        int n = skill.length;
        int[] s = new int[n + 1];
        Vec[] points = new Vec[n];
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + skill[i];
            points[i] = new Vec(s[i], skill[i]);
        }
        List<Vec> vs = convexHull(points);

        int m = mana.length;
        long start = 0;
        for (int j = 1; j < m; j++) {
            Vec p = new Vec(mana[j - 1] - mana[j], mana[j - 1]);
            // p.dot(vs[i]) is an unimodal func
            int l = -1, r = vs.size() - 1;
            while (l + 1 < r) {
                int mid = (l + r) >>> 1;
                if (p.dot(vs.get(mid)) > p.dot(vs.get(mid + 1))) {
                    r = mid;
                } else {
                    l = mid;
                }
            }
            start += p.dot(vs.get(r));
        }
        return start + (long) mana[m - 1] * s[n];
    }
}

