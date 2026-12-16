package Graph;
import java.util.*;


public class FindAllGroupsOfFarmland {
    public int[][] findFarmland(int[][] land) {
        int row = land.length;
        int col = land[0].length;

        boolean[][] visited = new boolean[row][col];
        List<int[]> res = new ArrayList<>();

        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int maxRow = i;
                    int maxCol = j;

                    Stack<int[]> stack = new Stack<>();
                    stack.push(new int[]{i, j});
                    visited[i][j] = true;

                    while (!stack.isEmpty()) {
                        int[] cell = stack.pop();

                        int r = cell[0];
                        int c = cell[1];

                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);

                        for (int k = 0; k < 4; k++) {
                            int x = r + delRow[k];
                            int y = c + delCol[k];

                            if (x >= 0 && x < row &&
                                    y >= 0 && y < col &&
                                    land[x][y] == 1 &&
                                    !visited[x][y]) {

                                visited[x][y] = true;
                                stack.push(new int[]{x, y});
                            }
                        }
                    }

                    res.add(new int[]{i, j, maxRow, maxCol});
                }
            }
        }

        return res.toArray(new int[0][]);
    }
}
class TestFarmland {
    public static void main(String[] args) {

        FindAllGroupsOfFarmland solution = new FindAllGroupsOfFarmland();

        // Test Case 1
        int[][] land1 = {
                {1, 0, 0},
                {0, 1, 1},
                {0, 1, 1}
        };

        // Test Case 2
        int[][] land2 = {
                {1, 1},
                {1, 1}
        };

        // Test Case 3
        int[][] land3 = {
                {0}
        };

        // Test Case 4
        int[][] land4 = {
                {1, 0, 1},
                {1, 0, 1},
                {0, 0, 0}
        };

        System.out.println("Test 1: " +
                Arrays.deepToString(solution.findFarmland(land1)));

        System.out.println("Test 2: " +
                Arrays.deepToString(solution.findFarmland(land2)));

        System.out.println("Test 3: " +
                Arrays.deepToString(solution.findFarmland(land3)));

        System.out.println("Test 4: " +
                Arrays.deepToString(solution.findFarmland(land4)));
    }
}