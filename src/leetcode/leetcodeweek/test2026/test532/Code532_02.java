package leetcode.leetcodeweek.test2026.test532;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/13 9:51
 * https://leetcode.cn/contest/weekly-contest-532/problems/count-pairs-with-equal-digit-sum-and-index-gap/
 */
public class Code532_02 {
    public static long countPairs(int[] nums, int d) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = nums.length;
        long ans = 0;
        for (int j = 0; j < n; j++) {
            int s = sum(nums[j]);
            if (j >= d) {
                cnt.merge(nums[j - d], 1, Integer::sum);
                ans += cnt.getOrDefault(s, 0);
            }
            nums[j] = s;
        }
        return ans;
    }

    public static int sum(int num) {
        int ans = 0;
        while (num > 0) {
            ans += num % 10;
            num /= 10;
        }
        return ans;
    }

    public static void main(String[] args) {
//        int[] arr = {12,21,30,3};
//        int d = 1;
//        int[] arr = {997928499,586992999,979654729,999599187};
//        int d = 3;
        int[] arr = {412361,999199879,999199996,607299,848889799};
        //             17     70        70       33         70
        int d = 2;
        System.out.println(countPairs(arr, d));
    }
}
