package leetcode.leetcodeweek.test2026.test532;

import java.util.Arrays;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/13 9:51
 * https://leetcode.cn/problems/longest-subsequence-with-prime-differences-ii/solutions/4066101/xiang-lin-xiang-guan-zi-xu-lie-dppythonj-vrfa/
 */
public class Code532_03 {
    public static int MX = 10000001;
    public static boolean[] isPrime = new boolean[MX];
    static {
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < MX; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < MX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }
    public static int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPrime[Math.abs(nums[i] - nums[j])]) {
                    f[i] = Math.max(f[i], f[j]);
                }
            }
            f[i]++;
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}
