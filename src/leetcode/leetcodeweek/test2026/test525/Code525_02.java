package leetcode.leetcodeweek.test2026.test525;

import java.util.Arrays;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/25 9:48
 * https://leetcode.cn/contest/weekly-contest-525/problems/maximize-sum-after-at-most-k-digit-rearrangements/
 */
public class Code525_02 {
    public static long maximizeSum1(int[] nums, int k) {
        // 错误
        Arrays.sort(nums);
        int n = nums.length;
        long ans = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (k > 0) {
                int cur = reverse(nums[i]);
                if (cur > nums[i]) {
                    ans += cur;
                    k--;
                } else {
                    ans += nums[i];
                }
            } else {
                ans += nums[i];
            }
        }
        return ans;
    }

    public static long maximizeSum2(int[] nums, int k) {
        int n = nums.length;
        int[][] tmp = new int[n][2];
        for (int i = 0; i < n; i++) {
            tmp[i][0] = nums[i];
            tmp[i][1] = reverse(nums[i]);
        }
        Arrays.sort(tmp, (a, b) -> {
            int i = a[1] - a[0];
            int j = b[1] - b[0];
            return j - i;
        });
        long ans = 0;
        for (int i = 0; i < n; i++) {
            if (k > 0) {
                ans += tmp[i][1];
                k--;
            } else {
                ans += tmp[i][0];
            }
        }
        return ans;
    }

    public static long maximizeSum(int[] nums, int k) {
        int n = nums.length;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            ans += x;
            char[] s = String.valueOf(x).toCharArray();
            Arrays.sort(s);
            int y = 0;
            for (int j = s.length - 1; j >= 0; j--) {
                y = y * 10 + s[j] - '0';
            }
            nums[i] = y - x;
        }
        Arrays.sort(nums);
        for (int i = n - 1; i >= n - k; i--) {
            ans += nums[i];
        }
        return ans;
    }

    private static int reverse(int num) {
        int len = getLen(num);
        int[] arr = new int[len];
        int i = 0;
        while (num > 0) {
            arr[i++] = num % 10;
            num /= 10;
        }
        Arrays.sort(arr);
        int ans = 0;
        for (i = len - 1; i >= 0; i--) {
            ans += arr[i] * Math.pow(10, i);
        }
        return ans;
    }

    public static int getLen(int n) {
        int len = 0;
        while (n > 0) {
            len++;
            n /= 10;
        }
        return len;
    }

    public static void main(String[] args) {
//        int[] arr = {102,90,14};
//        int k = 2;
        int[] arr = {3,6,24,13,17};
        int k = 1;
        System.out.println(maximizeSum(arr, k));
    }
}
