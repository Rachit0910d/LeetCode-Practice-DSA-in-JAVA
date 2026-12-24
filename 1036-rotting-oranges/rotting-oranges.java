class Solution {

    int[] x = { -1, 1, 0, 0 };
    int[] y = { 0, 0, -1, 1 };
    public boolean isValid(int i, int j, int n, int m) {
        if (i < 0 || i >= n || j < 0 || j >= m)
            return false;
        return true;
    }

    class Pair{
        int a;
        int b;

        Pair(int a, int b){
            this.a = a;
            this.b = b;
        }
    }

    public int orangesRotting(int[][] grid) {
        Queue<Pair> queue = new LinkedList<>();
        int fresh = 0;
        int time = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) fresh++;
                if(grid[i][j] == 2){
                    queue.add(new Pair(i, j));
                    grid[i][j] = -2;
                }
            }
        }

        while(!queue.isEmpty() && fresh > 0){
            time++;

            int size = queue.size();
            while(size-- != 0){
                Pair curr = queue.poll();
                int row = curr.a;
                int col = curr.b;

                for (int k = 0; k < 4; k++) {
                    int X = row + x[k];
                    int Y = col + y[k];

                    if(isValid(X, Y, grid.length, grid[0].length) && grid[X][Y] == 1){
                        queue.add(new Pair(X, Y));
                        grid[X][Y] = -2;
                        fresh--;
                    }
                }
            }
        }

        if(fresh > 0){
            return -1;
        }

        return time;
    }
}