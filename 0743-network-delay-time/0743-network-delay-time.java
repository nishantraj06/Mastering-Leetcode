class Solution {
    class Pair implements Comparable<Pair>{
        int cur ;
        int path ; 
        Pair(int cur , int path){
            this.cur = cur;
            this.path = path;
        }
        @Override
        public int compareTo(Pair p2){
            return path - p2.path;
        }
    }
    class Node{
        int x ;
        int wt;
        Node(int x , int wt){
            this.x = x;
            this.wt = wt;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<Node>>  graph = new ArrayList<>();
        for(int i = 0 ; i<n;i++)
            graph.add(new ArrayList<>());
        for(int i = 0 ; i<times.length ; i++){
            int u = times[i][0];
            int v = times[i][1];
            int w = times[i][2];
            graph.get(u-1).add(new Node(v-1,w));
        }
        boolean[] vist = new boolean[n];
        int[] dist = new int[n];
        for(int i = 0 ; i<n;i++)
            dist[i] = Integer.MAX_VALUE;
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        dist[k-1] = 0 ;
        pq.add(new Pair(k-1 , 0));
        while(!pq.isEmpty()){
            Pair p = pq.remove();
            if(!vist[p.cur]){
                vist[p.cur] = true;
                for(int i = 0 ; i<graph.get(p.cur).size() ; i++ ){
                    Node temp = graph.get(p.cur).get(i);
                    int u = p.cur;
                    int v = temp.x;
                    int w = temp.wt;
                    if(dist[v] > dist[u]+w){
                        dist[v] = dist[u]+w;
                        pq.add(new Pair(v,dist[v]));
                    }
                }
            }
        }
        int ans = -1;
        for(int i = 0 ; i<n;i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(dist[i] ,ans);
        }
        return ans;
    }
}