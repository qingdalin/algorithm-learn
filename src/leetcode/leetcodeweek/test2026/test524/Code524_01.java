package leetcode.leetcodeweek.test2026.test524;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/18 10:09
 * https://leetcode.cn/contest/weekly-contest-524/problems/minimum-deletions-to-make-array-sharp/description/
 */
public class Code524_01 {
    public static int minDeletions(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] == nums[i]) {
                ans++;
            }
        }
        return ans;
    }

    public static int minDeletions1(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int l = 0, r = 0; l < n; l = ++r) {
            while (r + 1 < n && nums[r + 1] == nums[l]) {
                r++;
                ans++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3};
        System.out.println(minDeletions(arr));
    }
}
