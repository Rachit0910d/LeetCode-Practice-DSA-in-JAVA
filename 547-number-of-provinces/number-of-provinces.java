class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[][] isVisited = new boolean[isConnected.length][isConnected[0].length];
        int provinces = 0;
        for (int i = 0; i < isConnected.length; i++) {
            for (int j = 0; j < isConnected[0].length; j++) {
                if(isConnected[i][j] == 1 && isVisited[i][j] == false){
                    findingCircleNum(isConnected, isVisited, i, j, isConnected.length);
                    provinces++;
                }
            }
        }
        return provinces;
    }

    public void findingCircleNum(int[][] isConnected, boolean[][] isVisited, int i, int j, int n){
        isVisited[i][j] = true;
        isVisited[j][i] = true;
        
        for (int k = 0; k < isConnected.length; k++) {

            if(isConnected[i][k] == 1 && isVisited[i][k] == false){
                findingCircleNum(isConnected, isVisited, i, k, n);
            }

            if(isConnected[k][j] == 1 && isVisited[k][j] == false){
                findingCircleNum(isConnected, isVisited, k, j, n);
            }
        }
        return;
    }
}