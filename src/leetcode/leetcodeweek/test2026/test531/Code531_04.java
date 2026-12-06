package leetcode.leetcodeweek.test2026.test531;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/6 10:01
 * https://leetcode.cn/problems/sort-array-using-prefix-reversals-ii/description/
 */
public class Code531_04 {
    static class Pair {
        int d;
        List<Integer> x;

        public Pair(int d, List<Integer> x) {
            this.d = d;
            this.x = x;
        }
    }
    public static int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;
        List<Integer> start = new ArrayList<>(n);
        for (int x : nums) {
            start.add(x);
        }
        List<Integer> target = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            target.add(i);
        }
        Map<List<Integer>, Integer> dis = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.d - b.d);
        dis.put(start, 0);
        pq.add(new Pair(0, start));
        while (!pq.isEmpty()) {
            Pair top = pq.poll();
            int d = top.d;
            List<Integer> x = top.x;
            if (x.equals(target)) {
                return d;
            }
            if (d > dis.get(x)) {
                continue;
            }
            for (int i = 0; i < pre.length; i++) {
                ArrayList<Integer> y = new ArrayList<>(x);
                Collections.reverse(y.subList(0, pre[i]));
                int newD = d + cost[i];
                if (newD < dis.getOrDefault(y, Integer.MAX_VALUE)) {
                    dis.put(y, newD);
                    pq.add(new Pair(newD, y));
                }
            }
        }
        return -1;
    }
}
