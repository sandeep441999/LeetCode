package graphs;

import java.util.ArrayDeque;

public class ShortestPathinBinaryMatrix {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        if (grid[0][0] == 1 || grid[n - 1][m - 1] == 1)
            return -1;
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] { 0, 0 });
        int[][] dir = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 }, { -1, -1 }, { -1, 1 }, { 1, -1 }, { 1, 1 } };
        boolean[][] visited = new boolean[n][m];
        visited[0][0] = true;
        int len = 0;
        while (!q.isEmpty()) {
            len++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] node = q.poll();
                int r = node[0];
                int c = node[1];
                if (r == n - 1 && c == n - 1)
                    return len;
                for (int[] d : dir) {
                    int row = r + d[0];
                    int col = c + d[1];

                    if (row >= 0 && row < n && col >= 0 && col < m && grid[row][col] == 0 && !visited[row][col]) {
                        visited[row][col] = true;
                        q.offer(new int[] { row, col });
                    }
                }
            }

        }
        return -1;
    }
}
