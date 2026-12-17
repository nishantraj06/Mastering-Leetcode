class Solution {
    public boolean valid(int i , int j ,boolean[][] vist , int change , int[][] image){
        
        if(i >= 0 && i < vist.length && j >= 0 && j < vist[0].length && vist[i][j] == false && image[i][j] == change ) return true;
        return false;
    }
    public void dfs(int[][] image, boolean[][] vist , int i, int j, int color , int change){
        vist[i][j] = true;
        int x[] = {1,-1,0, 0};
        int y[] = { 0,0,-1,1};
        for(int k = 0 ; k<4 ;k++){
            int row = x[k] + i;
            int col = y[k] + j ;
            if(valid(row,col,vist,change,image)){
                image[row][col] = color;
                dfs(image,vist,row,col,color,change);
            }

        }

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        boolean vist[][] = new boolean[n][m];
        int change = image[sr][sc];
        image[sr][sc] = color;
        dfs(image,vist,sr,sc,color,change);
        return image;
    }
}