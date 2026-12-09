class Solution {
    public int islandPerimeter(int[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    int sides = countNeighbours(i, j, grid);
                    count += 4 - sides;
                }
            }
        }
        return count;
    }

    int countNeighbours(int i, int j, int[][] grid) {
        int temp = 0;
        if (isLand(i + 1, j, grid)) temp++;
        if (isLand(i - 1, j, grid)) temp++;
        if (isLand(i, j + 1, grid)) temp++;
        if (isLand(i, j - 1, grid)) temp++;
        return temp;
    }

    boolean isLand(int r, int c, int[][] grid) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] == 1;
    }
}