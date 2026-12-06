package leetcode.leetcodeweek.test2026.test531;

import java.util.PriorityQueue;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/12/6 10:01
 * https://leetcode.cn/contest/weekly-contest-531/problems/minimum-steps-to-target-cell/description/
 */
public class Code531_02 {
    public static int MAXN = 1001;
    public static int n, m;
    public static int[][] dis = new int[MAXN][MAXN];
    public static boolean[][] vis = new boolean[MAXN][MAXN];
    public static PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    public static int[][] move = {
        {-1, 0},
        {0, 1},
        {1, 0},
        {0, -1},
    };
    public static int minStepsToTarget(int[][] grid, int[] target) {
        n = grid.length;
        m = grid[0].length;
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < m; j++) {
            if ((grid[0][j] & 1) == 1) {
                int cur = dijkstra(0, j, target, grid);
                if (cur != -1) {
                    ans = Math.min(ans, cur);
                }
            }
        }
        for (int j = 0; j < m; j++) {
            if (((grid[n - 1][j] >> 2) & 1) == 1) {
                int cur = dijkstra(n - 1, j, target, grid);
                if (cur != -1) {
                    ans = Math.min(ans, cur);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            if (((grid[i][0] >> 3) & 1) == 1) {
                int cur = dijkstra(i, 0, target, grid);
                if (cur != -1) {
                    ans = Math.min(ans, cur);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            if (((grid[i][m - 1] >> 1) & 1) == 1) {
                int cur = dijkstra(i, m - 1, target, grid);
                if (cur != -1) {
                    ans = Math.min(ans, cur);
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private static int dijkstra(int i, int j, int[] t, int[][] grid) {
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {
                dis[x][y] = Integer.MAX_VALUE;
                vis[x][y] = false;
            }
        }
        heap.clear();
        dis[i][j] = 1;
        heap.add(new int[]{1, i, j});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int d = cur[0], x = cur[1], y = cur[2];
            if (x == t[0] && y == t[1]) {
                return d;
            }
            if (vis[x][y]) {
                continue;
            }
            vis[x][y] = false;
            for (int k = 0; k < 4; k++) {
                if (((grid[x][y] >> k) & 1) == 1) {
                    int nx = x + move[k][0];
                    int ny = y + move[k][1];
                    if (nx >= 0 && ny >= 0 && nx < n && ny < m && dis[nx][ny] > d + 1) {
                        dis[nx][ny] = d + 1;
                        heap.add(new int[] {dis[nx][ny], nx, ny});
                    }
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
//        int[][] arr = {
//            {3,12,0},
//            {0,3,8},
//        };
//        int[] target = {1,2};
        int[][] arr = {
            {12,5},
            {1,1},
        };
        int[] target = {0,0};
        System.out.println(minStepsToTarget(arr, target));
    }
}
