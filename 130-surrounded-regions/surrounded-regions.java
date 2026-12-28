class Solution {
    int[] x = {-1, 1, 0, 0};
    int[] y = {0, 0, -1, 1};

    public boolean isValid(int i, int j, int n, int m){
        if(i < 0 || i >= n || j< 0 || j >= m){
            return false;
        }
        return true;
    }

    public void solve(char[][] board) {
        for (int i = 0; i < board[0].length; i++) {
            // 1st row
            if(board[0][i] == 'O'){
            solvingMatrix(board, 0, i, board.length, board[0].length);
            }
        }

        for (int i = 0; i < board[0].length; i++) {
            // lst row
            if(board[board.length-1][i] == 'O'){
                solvingMatrix(board, board.length-1, i, board.length, board[0].length);
            }
        }

        for (int i = 0; i < board.length; i++) {
            // 1st col
            if(board[i][0] == 'O'){
                solvingMatrix(board, i, 0, board.length, board[0].length);
            }
        }

        for (int i = 0; i < board.length; i++) {
            // lst col
            if(board[i][board[0].length-1] == 'O'){
                solvingMatrix(board, i, board[0].length - 1, board.length, board[0].length);
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(board[i][j] == '#'){
                    board[i][j] = 'O';
                } else{
                    board[i][j] = 'X';
                }
            }
        }

    }

    void solvingMatrix(char[][] board, int i, int j, int n, int m){
        board[i][j] = '#';

        for (int k = 0; k < 4; k++) {
            int row = i + x[k];
            int col = j + y[k];

            if(isValid(row, col, n, m) && board[row][col] == 'O'){
                solvingMatrix(board, row, col, n, m);
            }
        }

        return;
    }
}