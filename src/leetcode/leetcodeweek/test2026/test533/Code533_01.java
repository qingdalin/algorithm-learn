package leetcode.leetcodeweek.test2026.test533;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/20 10:28
 * https://leetcode.cn/contest/weekly-contest-533/problems/total-character-score/description/
 */
public class Code533_01 {
    public static int calculateScore(String word, String chars, int[] limits) {
        Map<Character, Integer> cnt = new HashMap<>();
        int ans = 0;
        char[] s1 = word.toCharArray();
        for (int i = 0; i < s1.length; i++) {
            cnt.put(s1[i], cnt.getOrDefault(s1[i], 0) + 1);
        }
        char[] s2 = chars.toCharArray();
        for (int i = 0; i < s2.length; i++) {
            int c1 = cnt.getOrDefault(s2[i], 0);
            ans += Math.min(c1,limits[i]);
        }
        return ans;
    }
}
