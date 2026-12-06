package leetcode.leetcodeweek.test2026.test531;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/6 10:01
 * https://leetcode.cn/problems/minimum-operations-to-make-array-palindromic/solutions/4064250/bing-cha-ji-pythonjavacgo-by-endlesschen-apgv/
 */
public class Code531_03 {
    public Map<Integer, Integer> fa = new HashMap<>();
    public int minOperations(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length / 2; i++) {
            int x = find(nums[i]);
            int y = find(nums[nums.length - 1 - i]);
            if (x != y) {
                fa.put(x, y);
                ans++;
            }
        }
        return ans;
    }

    private int find(int x) {
        fa.putIfAbsent(x, x);
        if (fa.get(x) != x) {
            fa.put(x, find(fa.get(x)));
        }
        return fa.get(x);
    }
}
