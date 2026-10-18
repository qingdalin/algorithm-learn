package leetcode.leetcodeweek.test2026.test524;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/18 10:09
 * https://leetcode.cn/problems/find-root-of-a-colored-tree/description/
 */
public class Code524_03 {
    public static int[] mp = new int[128];
    static {
        mp['W'] = 0;
        mp['R'] = 1;
        mp['B'] = 2;
    }
    public static int findColoredRoot(int[][] edges, String colors) {
        char[] s = colors.toCharArray();
        int n = s.length;
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, a -> new ArrayList<>());
        for (int[] e : edges) {
            int x = e[0];
            int y = e[1];
            g[x].add(y);
            g[y].add(x);
        }
        int ans = -1;
        for (int x = 0; x < g.length; x++) {
            List<Integer> to = g[x];
            if (to.size() > 3) {
                // 一个点至多三个邻居
                return -1;
            }
            int[] cnt = new int[3];
            for (Integer y : to) {
                cnt[mp[s[y]]]++;
            }
            int colorX = mp[s[x]];
            // 不能有邻居和 x 颜色相同，或者 x 的父节点的颜色个数超过 1
            // 刚好符合题意的父子关系
            if (cnt[colorX] > 0 || cnt[(colorX + 2) % 3] > 1) {
                return -1;
            }
            if (to.size() < 3 && cnt[(colorX + 2) % 3] == 0) {
                // 不能有多个点能是根，那样当一个点是根的时候，另一个点不满足要求
                if (ans >= 0) {
                    return -1;
                }
                ans = x;
            }
        }
        return ans;
    }
}
