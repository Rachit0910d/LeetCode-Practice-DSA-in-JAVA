class Solution {
    public class pair<T,V>{
        T first;
        V second;

        pair(T first, V second){
            this.first = first;
            this.second = second;
        }
    }
     public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<pair<Integer,Integer>>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < times.length; i++) {
            int src = times[i][0];
            int dest = times[i][1];
            int time = times[i][2];

            adj.get(src).add(new pair<>(dest, time));
        }

        PriorityQueue<pair<Integer, Integer>> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a.first, b.first));
        int[] dist = new int[n+1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;
        minHeap.offer(new pair<Integer,Integer>(0, k));
        while(!minHeap.isEmpty()){
            pair<Integer, Integer> curr = minHeap.poll();
            int d = curr.first;
            int node = curr.second;

            if(d > dist[node]) continue;

            for (int i = 0; i < adj.get(node).size(); i++) {
                int neigh = adj.get(node).get(i).first;
                int time = adj.get(node).get(i).second;

                if(d + time < dist[neigh]){
                    dist[neigh] = d + time;
                    minHeap.offer(new pair<Integer,Integer>(d+time, neigh));
                }

            }
        }

        int max = 0;
        for (int i = 1; i <= n; i++) {
            if(dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }
        return max;
    }
}