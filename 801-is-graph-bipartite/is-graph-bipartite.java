class Solution {
    boolean res = true;
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        for (int i = 0; i < color.length; i++) {
            color[i] = -1;
        }

        for (int i = 0; i < color.length; i++) {
            if(color[i] == -1){
                checkingBipartite(graph, i, color, 0);
            }
        }
        return res;
    }

    public void checkingBipartite(int[][] graph, int node, int[] color, int c){
        color[node] = c;

        for (int i = 0; i < graph[node].length; i++) {
            int neigh = graph[node][i];

            if(color[neigh] != -1 && color[neigh] == c){
                res = false;
            }
            if(color[neigh] == -1){
                checkingBipartite(graph, neigh, color, 1-c);
            }
        }
        return;
    }
}