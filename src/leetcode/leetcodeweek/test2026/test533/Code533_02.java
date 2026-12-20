package leetcode.leetcodeweek.test2026.test533;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/20 10:28
 * https://leetcode.cn/contest/weekly-contest-533/problems/sum-of-subarray-extremum-ratios-iii/
 */
public class Code533_02 {
    public static long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long ans = 0;
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                cnt = 1;
            } else {
                cnt++;
            }
            ans += cnt;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {2,2,5};
        System.out.println(extremumRatioSum(arr));
    }
}
