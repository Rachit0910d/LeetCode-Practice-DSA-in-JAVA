class Solution {
    public class pair<t,v>{
        t first;
        v second;

        pair(t f, v s){
            first = f;
            second = s;
        }
    }

    public boolean isValid(int i, int j , int n){
        if(i < 0 || i >= n || j < 0 || j >= n) return false;
        return true;
    }
    public int swimInWater(int[][] grid) {
        int n = grid.length;

        int[][] ans = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans[i][j] = Integer.MAX_VALUE;
            }
        }
        ans[0][0] = grid[0][0];
        PriorityQueue<pair<Integer, pair<Integer, Integer>>> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.first, b.first));

        minHeap.offer(new pair<>(grid[0][0], new pair<>(0, 0)));

        int[] x = { -1, 1, 0, 0 };
        int[] y = { 0, 0, -1, 1 };

        while (!minHeap.isEmpty()) {
            pair<Integer, pair<Integer, Integer>> curr = minHeap.poll();
            int t = curr.first;
            int i = curr.second.first;
            int j = curr.second.second;

            if (t > ans[i][j])
                continue;

            for (int k = 0; k < 4; k++) {
                int row = i + x[k];
                int col = j + y[k];

                if (!isValid(row, col, n))
                    continue;

                int newMoney = Math.max(t, grid[row][col]);

                if (newMoney < ans[row][col]) {
                    ans[row][col] = newMoney;
                    minHeap.offer(new pair<>(newMoney, new pair<>(row, col)));
                }
            }
        }
        return ans[n - 1][n - 1];
    }
}