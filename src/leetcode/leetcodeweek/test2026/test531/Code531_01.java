package leetcode.leetcodeweek.test2026.test531;

import java.util.Arrays;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/6 10:01
 * https://leetcode.cn/contest/weekly-contest-531/problems/k-step-array-simulation/description/
 */
public class Code531_01 {
    public static int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < n; j++) {
                int delta = 0;
                if (j > 0 && nums[j] > nums[j - 1]) {
                    delta++;
                }
                if (j < n - 1 && nums[j] <= nums[j + 1]) {
                    delta--;
                }
                ans[j] = nums[j] + delta;
            }
            nums = ans;
            ans = new int[n];
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = {93,93};
        int k = 3;
        System.out.println(Arrays.toString(simulateArray(arr, k)));
    }
}
