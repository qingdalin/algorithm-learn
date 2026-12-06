package leetcode.leetcodeweek.test2026.test531;

import java.util.ArrayList;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/6 10:01
 * https://leetcode.cn/contest/weekly-contest-531/problems/minimum-steps-to-target-cell/description/
 */
public class Code531_02_2 {
    public static int[][] dirs = {
        {-1, 0},
        {0, 1},
        {1, 0},
        {0, -1},
    };

    public static int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length, n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        ArrayList<int[]> q = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int mask = grid[i][j];
                if (i == 0 && (mask & 1) > 0 ||
                    j == n - 1 && (mask & 2) > 0 ||
                    i == m - 1 && (mask & 4) > 0 ||
                    j == 0 && (mask & 8) > 0) {
                    q.add(new int[]{i, j});
                    vis[i][j] = true;
                }
            }
        }
        for (int step = 1; !q.isEmpty(); step++) {
            ArrayList<int[]> tmp = q;
            q = new ArrayList<>();
            for (int[] p : tmp) {
                int x = p[0];
                int y = p[1];
                if (x == target[0] && y == target[1]) {
                    return step;
                }
                int mask = grid[x][y];
                for (int i = 0; i < 4; i++) {
                    int nx = x + dirs[i][0];
                    int ny = y + dirs[i][1];
                    if ((mask >> i & 1) > 0 && nx >= 0 && nx < m && ny >= 0 && ny < n && !vis[nx][ny]) {
                        vis[nx][ny] = true;
                        q.add(new int[] {nx, ny});
                    }
                }
            }
        }
        return -1;
    }

    //


    public static void main(String[] args) {
//        int[][] arr = {
//            {3,12,0},
//            {0,3,8},
//        };
//        int[] target = {1,2};
        int[][] arr = {
            {2, 14, 8},
            {0, 3, 12},
        };
        int[] target = {1, 2};
//        int[][] arr = {
//            {12,5},
//            {1,1},
//        };
//        int[] target = {0,0};
        System.out.println(minStepsToTarget(arr, target));
    }
}
