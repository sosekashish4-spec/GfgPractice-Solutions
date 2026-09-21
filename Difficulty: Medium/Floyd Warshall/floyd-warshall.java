class Solution {
    public void floydWarshall(int[][] dist) {
         for(int i=0;i<dist.length;i++){
             for(int j=0;j<dist.length;j++){
                 for(int k=0;k<dist.length;k++){
                     if(dist[j][i]!=Math.pow(10,8) && dist[i][k]!=Math.pow(10,8))
                        dist[j][k]=Math.min(dist[j][i]+dist[i][k],dist[j][k]);
                 }
             }
         }
    }
}