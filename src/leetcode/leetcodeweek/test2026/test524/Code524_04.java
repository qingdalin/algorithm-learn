package leetcode.leetcodeweek.test2026.test524;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/18 10:09
 * https://leetcode.cn/problems/minimum-interval-selection-to-cover-target-intervals/description/
 */
public class Code524_04 {
    public static int minSelection(int[][] availableIntervals, int[][] targetIntervals) {
        Arrays.sort(availableIntervals, (a, b) -> a[0] - b[0]);
        // 已建造的桥的右端点
        int curEnd = 0;
        // 下一座桥的右端点的最大值
        int nextEnd = 0;
        int i = 0, ans = 0;
        for (int[] target : merge(targetIntervals)) {
            int tarL = target[0], tarR = target[1];
            while (curEnd < tarR) {
                // 当前最靠左的未覆盖位置
                int uncover = Math.max(tarL, curEnd);
                while (i < availableIntervals.length && availableIntervals[i][0] <= uncover) {
                    nextEnd = Math.max(nextEnd, availableIntervals[i][1]);
                    i++;
                }
                if (nextEnd < uncover || nextEnd == uncover && uncover < tarR) {
                    return -1;
                }
                curEnd = nextEnd;
                ans++;
            }
        }
        return ans;
    }

    public static List<int[]> merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> ans = new ArrayList<>();
        for (int[] p : intervals) {
            int m = ans.size();
            if (m > 0 && p[0] <= ans.get(m - 1)[1]) {
                ans.get(m - 1)[1] = Math.max(ans.get(m - 1)[1], p[1]);
            } else {
                ans.add(p);
            }
        }
        return ans;
    }
}
