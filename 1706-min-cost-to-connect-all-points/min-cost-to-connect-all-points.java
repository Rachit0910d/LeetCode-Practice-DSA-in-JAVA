class Solution {
    class pair<T, V> {
        T first;
        V second;

        pair(T first, V second) {
            this.first = first;
            this.second = second;
        }
    }
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<pair<Integer, Integer>> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a.first, b.first));

        int[] isVisited = new int[points.length];
        Arrays.fill(isVisited, 0);
        minHeap.offer(new pair<>(0, 0));
        
        int sum = 0;

        while(!minHeap.isEmpty()){
            pair<Integer, Integer> curr = minHeap.poll();
            int wt = curr.first;
            int node = curr.second;

            int x1 = points[node][0];
            int y1 = points[node][1];

            if(isVisited[node] == 1){
                continue;
            }
            isVisited[node] = 1;
            sum += wt;

            for (int i = 0; i < points.length; i++) {
                if(i == node) continue;
                if(isVisited[i] == 0){
                    int x2 = points[i][0];
                int y2 = points[i][1];

                int newt = Math.abs(x1-x2) + Math.abs(y1-y2);

                minHeap.offer(new pair<Integer,Integer>(newt, i));
                }
                  
            }
        }

        return sum;  
    }
}