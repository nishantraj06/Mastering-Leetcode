class Solution {
    class Pair implements Comparable<Pair>{
        int x ;
        int y ;
        int dist;
        Pair(int x , int y , int dis){
            this.x = x;
            this.y = y;
            this.dist = dis;
        }
        @Override
        public int compareTo(Pair p){
            return this.dist -  p.dist ;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i = 0 ; i<points.length;i++){
              int x = points[i][0] ;
              int y = points[i][1] ;
              int dist = (x*x)+(y*y);
              pq.add(new Pair(x,y,dist));
        }
        
        int[][] result = new int[k][2];
         for(int i = 0 ; i<k;i++){
             Pair temp = pq.remove();
             result[i][0] = temp.x;
             result[i][1] = temp.y;
              
        }
        return result;
    }
}