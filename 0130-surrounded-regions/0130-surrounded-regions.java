class Solution {
    public boolean valid(char[][] board , int row , int col){
        if(row >= 0 && row < board.length && col >= 0 && col < board[0].length && board[row][col] == 'O')
        return true;
        return false;
    }
    public void dfs(char[][] board , int i , int j){
        board[i][j] = '#';
        int x[] = {1,-1,0,0};
        int y[] = {0,0,1,-1};

        for(int k = 0 ; k<4;k++){
            int row = i + x[k]; 
            int col = j + y[k];
            if(valid(board , row,col)){
                dfs(board,row,col);
            }
        }
    }
    public void solve(char[][] board) {
        int n = board.length -1;
        int m = board[0].length -1 ;

        for(int i =0 ; i<=m;i++){
            if(board[0][i] == 'O'){
                dfs(board , 0 , i);
            }
        }
        for(int i =0 ; i<=m;i++){
            if(board[n][i] == 'O'){
                dfs(board , n , i);
            }
        }for(int i =0 ; i<=n;i++){
            if(board[i][0] == 'O'){
                dfs(board , i , 0);
            }
        }
        for(int i =0 ; i<=n;i++){
            if(board[i][m] == 'O'){
                dfs(board , i , m);
            }
        }
        for(int i = 0 ; i<=n ; i++){
            for(int j= 0 ; j<=m ;j++){

                if(board[i][j] == 'O') board[i][j] = 'X';
                if(board[i][j] == '#') {
                   
                    board[i][j] = 'O';
                }
            }
        }
        return ;
    }
}