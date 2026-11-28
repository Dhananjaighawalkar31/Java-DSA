package Graph;

public class NumberOfEnclaves {

    public void dfs(int[][] grid, int m, int n,
                    boolean[][] visited, int i, int j, int[] c) {

        if (i >= m || j >= n || i < 0 || j < 0 ||
                visited[i][j] || grid[i][j] != 1) {
            return;
        }

        visited[i][j] = true;
        c[0]++;

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        for (int k = 0; k < 4; k++) {
            int x = i + delRow[k];
            int y = j + delCol[k];

            if (x >= 0 && x < m && y >= 0 && y < n
                    && !visited[x][y] && grid[x][y] == 1) {
                dfs(grid, m, n, visited, x, y, c);
            }
        }
    }

    public int cntOnes(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int[] c = {0};

        // Mark all boundary-connected land cells.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if ((i == 0 || j == 0 || i == m - 1 || j == n - 1)
                        && grid[i][j] == 1) {
                    dfs(grid, m, n, visited, i, j, c);
                }
            }
        }

        // Reset count to count only enclave cells.
        c[0] = 0;

        // Count all remaining unvisited land cells.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    dfs(grid, m, n, visited, i, j, c);
                }
            }
        }

        return c[0];
    }
}