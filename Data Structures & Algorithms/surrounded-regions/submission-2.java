class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        for(int i =0; i < n; i++){
            if(board[0][i] == 'O')
                dfs(board, 0, i);
            if(board[m -1][i] == 'O')
                dfs(board, m - 1, i);
            
        }
        for(int i =0; i < m; i++){
            if(board[i][0] == 'O')
                dfs(board, i, 0);
            if(board[i][n - 1] == 'O')
                dfs(board, i, n - 1);
            
        }


        for(int i =0; i < m ; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'O')
                    board[i][j] = 'X';
                
            }
        }
        for(int i =0; i < m ; i++){
            for(int j = 0; j < n;j++){
                if(board[i][j] == 'k')
                    board[i][j] = 'O';
                
            }
        }
    }

    public void dfs(char[][] board, int row, int col ){
        board[row][col] = 'k';

        int[] xs =  {1, -1, 0, 0}; 
        int[] ys =  {0, 0, 1, -1}; 

        for(int i =0; i < 4; i++){
            int newX = row + xs[i];
            int newY = col + ys[i];

            if(newX < 0 || newY < 0 ||
                newX >= board.length || newY >= board[0].length)
                continue;

            if(board[newX][newY] != 'k' && board[newX][newY] == 'O')
                dfs(board, newX, newY);
        }
    }

}
