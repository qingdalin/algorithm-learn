package leetcode.leetcodeweek.test2026.test525;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/25 9:48
 * https://leetcode.cn/contest/weekly-contest-525/problems/binary-digit-score/description/
 */
public class Code525_01 {
    public static int calculateScore(int a, int b) {
        int s1 = Integer.bitCount(a);
        int s2 = Integer.bitCount(b);
        return s1 >= s2 ? s1 * s2 : s2 / s1;
    }

    public static int calculateScore1(int a, int b) {
        int s1 = cnt(a);
        int s2 = cnt(b);
        if (s1 >= s2) {
            return s1 * s2;
        } else {
            return s2 / s1;
        }
    }

    public static int cnt(int num) {
        int cnt = 0;
        while (num > 0) {
            if ((num & 1) == 1) {
                cnt++;
            }
            num >>= 1;
        }
        return cnt;
    }
}
