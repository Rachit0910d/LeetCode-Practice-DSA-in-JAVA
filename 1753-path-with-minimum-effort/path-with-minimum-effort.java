class Solution {
    public class pair<T,V>{
        T first;
        V second;

        pair(T f, V s){
            first = f;
            second = s;
        }
    }
    public boolean isValid(int i, int j, int n, int m){
        if(i < 0 || i >= n || j < 0 || j >= m) return false;
        return true;
    }
    public int minimumEffortPath(int[][] heights) {
       
        int n = heights.length;
        int m = heights[0].length;

        int[][] ans = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                ans[i][j] = Integer.MAX_VALUE;
            }
        }

        PriorityQueue<pair<Integer, pair<Integer, Integer>>> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.first, b.first));

        int[] x = {-1, 1, 0, 0};
        int[] y = {0, 0, -1, 1};

        ans[0][0] = 0;
        minHeap.offer(new pair<>(0, new pair<>(0,0)));

        while(!minHeap.isEmpty()){
            pair<Integer, pair<Integer, Integer>> curr = minHeap.poll();
            int d = curr.first;
            int i = curr.second.first;
            int j = curr.second.second;

            if(d > ans[i][j]) continue;
            
            for (int k = 0; k < 4; k++) {
                int row = i + x[k];
                int col = j + y[k];

                if(!isValid(row, col, n, m)) continue;

                int absDiff = Math.abs(heights[i][j] - heights[row][col]);
                int newWt = Math.max(absDiff, d);

                if(newWt < ans[row][col]){
                    ans[row][col] = newWt;
                    minHeap.offer(new pair<>(newWt, new pair<>(row, col)));
                }
            }
        }

        return ans[n-1][m-1];   
    
    }
}