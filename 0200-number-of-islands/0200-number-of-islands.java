class Solution {
    class pair{
        int x ; int y;
         pair(int x , int y){
                this.x = x;
                this.y = y;
               
        }
        
    }
    public boolean check(int i , int j ,boolean[][] vist , char[][] grid ){
        if(i >= 0 && i < grid.length && j >= 0 && j < grid[0].length && vist[i][j] == false && grid[i][j] == '1'){
            
            return true;
        }
        return false;
    }
    public void bfs(int i , int  j , boolean[][] vist , char[][] grid){
        int x[] = {0,1,-1,0};
        int y[] = {-1,0,0,1};
            Queue<pair> q = new LinkedList<>();
            q.add(new pair(i,j));
            while(!q.isEmpty()){
                pair p = q.remove();
                for(int k = 0 ; k<4;k++){
                    if(check(p.x+x[k] , p.y+y[k] , vist , grid)){
                         vist[p.x+x[k]][p.y+y[k]] = true;
                        pair  n =  new pair(p.x+x[k] , p.y+y[k]);
                        q.add(n);
                        
                    }
                }
            }
    }
    public int numIslands(char[][] grid) {
        boolean vist[][] = new boolean[grid.length][grid[0].length];
        
        int count = 0;
        for(int i = 0 ; i<grid.length;i++){
            for(int j= 0 ; j<grid[i].length ; j++){
                if(grid[i][j] == '1' && vist[i][j] == false)
                {
                    vist[i][j] = true;
                    bfs(i,j,vist,grid);
                  count++;
                    
                }
                
            }
        }
        return count;
    }
}