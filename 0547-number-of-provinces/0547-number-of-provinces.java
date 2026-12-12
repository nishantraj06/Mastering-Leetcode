class Solution {
    public void dfs(int[][] graph , int src , boolean[] vist){
        vist[src] = true;
        for(int i = 0 ; i<graph.length ; i++){
            if(i == src) continue;
            else if(graph[src][i] == 1 && !vist[i] )
                dfs(graph,i,vist);
        }
    }
    public int findCircleNum(int[][] isConnected) {
        boolean[] vist = new boolean[isConnected.length];
        int count = 0;
        for(int i = 0 ; i<isConnected.length;i++){
            if(!vist[i]){
                count++;
                dfs(isConnected , i , vist);
            }
        }
        return count;
    }
}