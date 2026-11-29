package Graph;

public class ConnectedCellsInGrid {

    public static void dfs(int[][] arr, int m, int n,
                           boolean[][] visited, int i, int j, int[] c) {

        if (i >= m || i < 0 || j >= n || j < 0 ||
                visited[i][j] || arr[i][j] == 0) {
            return;
        }

        c[0]++;
        visited[i][j] = true;

        int[] delRow = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] delCol = {0, 1, 1, 1, 0, -1, -1, -1};

        for (int k = 0; k < 8; k++) {

            int x = i + delRow[k];
            int y = j + delCol[k];

            if (x >= 0 && x < m && y >= 0 && y < n &&
                    !visited[x][y] && arr[x][y] == 1) {

                dfs(arr, m, n, visited, x, y, c);
            }
        }
    }

    public static int connectedCell(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean[][] visited = new boolean[m][n];

        int maxRegion = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (!visited[i][j] && matrix[i][j] == 1) {

                    int[] count = {0};

                    dfs(matrix, m, n, visited, i, j, count);

                    maxRegion = Math.max(maxRegion, count[0]);
                }
            }
        }

        return maxRegion;
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 1, 0, 0},
                {0, 1, 1, 0},
                {0, 0, 1, 0},
                {1, 0, 0, 0}
        };

        System.out.println(connectedCell(matrix));
    }
}
