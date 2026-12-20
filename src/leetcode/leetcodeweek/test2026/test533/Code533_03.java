package leetcode.leetcodeweek.test2026.test533;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/20 10:28
 * https://leetcode.cn/contest/weekly-contest-533/problems/count-good-arrays/
 */
public class Code533_03 {
    public static int countGoodArrays(int[] nums) {
        int n = nums.length;
        int mod = 1000000007;
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }
        int[][] f = new int[n][mx + 2];
        for (int j = 1; j <= nums[0]; j++) {
            f[0][j] = 1;
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= nums[i]; j++) {
                f[i][j] = (int) (((long)f[i - 1][j - 1] + f[i - 1][j] + f[i - 1][j + 1]) % mod);
            }
        }
        long ans = 0;
        for (int j = 1; j <= nums[n - 1]; j++) {
            ans += f[n - 1][j];
        }
        return (int) (ans % mod);
    }

    public static void main(String[] args) {
        int[] nums = {2,100,2};
        System.out.println(countGoodArrays(nums));
    }
}
