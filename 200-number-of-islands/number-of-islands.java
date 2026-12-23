class Solution {
    int[] x = { -1, 1, 0, 0 };
    int[] y = { 0, 0, -1, 1 };

    public int numIslands(char[][] grid) {
        boolean[][] isVisited = new boolean[grid.length][grid[0].length];
        int res = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1' && isVisited[i][j] == false) {
                    exploringIsland(grid, isVisited, i, j, grid.length, grid[0].length);
                    res++;
                }
            }
        }
        return res;
    }

    public void exploringIsland(char[][] grid, boolean[][] isVisited, int i, int j, int n, int m){
        isVisited[i][j] = true;

        for (int k = 0; k < 4; k++) {
            int row = i + x[k];
            int col = j + y[k];

            if(isValid(row, col, n, m) && grid[row][col] == '1' && isVisited[row][col] == false){
                exploringIsland(grid, isVisited, row, col, n, m);
            }
        }
        return;
    }

    public boolean isValid(int i, int j, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m)
            return false;
        return true;
    }
}