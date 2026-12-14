package DailyLeetcode;

public class Q32_countPyramids {
    public int countInvertedPyramids(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (grid[i][j] > 0 && grid[i - 1][j] > 0) { // Can grid[i][j] be apex of inverted pyramid
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }
        return result;
    }

    public int countPyramids(int[][] grid) {
        // Clone the grid first because countInvertedPyramids modifies values in-place
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }

        int result = countInvertedPyramids(copy);

        // Reverse the rows of the original grid to count upright pyramids
        for (int top = 0, bottom = grid.length - 1; top < bottom; top++, bottom--) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
        }

        result += countInvertedPyramids(grid);

        return result;
    }
}
