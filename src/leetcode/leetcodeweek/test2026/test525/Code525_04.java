package leetcode.leetcodeweek.test2026.test525;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/25 9:48
 * https://leetcode.cn/problems/count-frequency-staircase-subarrays-ii/description/
 */
public class Code525_04 {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> pos = new HashMap<>();
        int[] idxInPos = new int[n];
        for (int i = 0; i < n; i++) {
            List<Integer> ps = pos.computeIfAbsent(nums[i], a -> new ArrayList<>());
            idxInPos[i] = ps.size();
            ps.add(i);
        }
        List<Integer> firsts = new ArrayList<>();
        Map<Integer, Integer> firstPos = new HashMap<>();
        int ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            firstPos.put(x, i);
            int j = firsts.indexOf(x);
            if (j != 0) {
                if (j >= 0) {
                    firsts.remove(j);
                }
                firsts.add(0, x);
            }
            int m = firsts.size();
            if (m * (m + 1) / 2 > n) {
                firsts.remove(firsts.size() - 1);
            }
            int mx = 0, mn = n;
            int r = i;
            for (int cnt = 1; cnt <= firsts.size(); cnt++) {
                x = firsts.get(cnt - 1);
                r += cnt;
                List<Integer> ps = pos.get(x);
                int k = idxInPos[firstPos.get(x)] + cnt - 1;
                if (k >= ps.size()) {
                    break;
                }
                if (k < ps.size() - 1) {
                    mn = Math.min(mn, ps.get(k + 1));
                }
                if (r > mn) {
                    break;
                }
                mx = Math.max(mx, ps.get(k));
                if (mx < r) {
                    ans++;
                }
            }
        }
        return ans;
    }
}
