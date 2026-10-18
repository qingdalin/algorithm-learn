package leetcode.leetcodeweek.test2026.test524;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * @author: 汪大鹏
 * @version: 1.0.0
 * @date: 2026/10/18 10:09
 * https://leetcode.cn/contest/weekly-contest-524/problems/last-visited-cell-in-a-directional-grid/
 */
public class Code524_02 {
    public static int[] lastVisitedCell(char[][] grid) {
        Map<Character, int[]> move = new HashMap<>();
        move.put('L', new int[] {0, -1});
        move.put('R', new int[] {0, 1});
        move.put('U', new int[] {-1, 0});
        move.put('D', new int[] {1, 0});
        int n = grid.length, m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int[] cur = new int[] {0,0};
        while (true) {
            int x = cur[0], y = cur[1];
            if (vis[x][y]) {
                return new int[] {x, y};
            }
            vis[x][y] = true;
            int[] dir = move.get(grid[x][y]);
            int nx = x + dir[0];
            int ny = y + dir[1];
            if (nx < 0 || nx >= n || ny < 0 || ny >= m || vis[nx][ny]) {
                return new int[] {x, y};
            }
            cur = new int[] {nx, ny};
        }
    }

    public static int[] lastVisitedCell1(char[][] grid) {
        Map<Character, int[]> move = new HashMap<>();
        move.put('L', new int[] {0, -1});
        move.put('R', new int[] {0, 1});
        move.put('U', new int[] {-1, 0});
        move.put('D', new int[] {1, 0});
        int n = grid.length, m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        Deque<int[]> que = new ArrayDeque<>();
        que.addFirst(new int[]{0,0});
        while (!que.isEmpty()) {
            int[] cur = que.pollLast();
            int x = cur[0], y = cur[1];
            if (vis[x][y]) {
                return new int[] {x, y};
            }
            vis[x][y] = true;
            int[] dir = move.get(grid[x][y]);
            int nx = x + dir[0];
            int ny = y + dir[1];
            if (nx < 0 || nx >= n || ny < 0 || ny >= m || vis[nx][ny]) {
                return new int[] {x, y};
            }
            que.addFirst(new int[] {nx, ny});
        }
        return new int[] {0,0};
    }

    public static void main(String[] args) {
//        char[][] arr = {
//            {'R','D'},
//            {'U','L'},
//        };
        char[][] arr = {
            {'R','R','R'},

        };
        System.out.println(Arrays.toString(lastVisitedCell(arr)));
    }
}
