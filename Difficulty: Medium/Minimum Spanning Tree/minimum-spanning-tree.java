class Triplet implements Comparable<Triplet>{
    int node;
    int par;
    int wgt;
    Triplet(int node,int par,int wgt){
        this.node=node;
        this.par=par;
        this.wgt=wgt;
    }
    public int compareTo(Triplet t){
        if(this.wgt==t.wgt) return Integer.compare(this.node,t.node);
        return Integer.compare(this.wgt,t.wgt);
    }
}

class Pair implements Comparable<Pair>{
    int node;
    int wgt;
    Pair(int node,int wgt){
        this.node=node;
        this.wgt=wgt;
    }
    public int compareTo(Pair p){
        if(this.wgt==p.wgt) return Integer.compare(this.node,p.node);
        return Integer.compare(this.wgt,p.wgt);
    }
}

class Solution {
    static int sum;
    public void minspan(boolean[] visited,ArrayList<ArrayList<Pair>>adj,int V,PriorityQueue<Triplet>pq){
        pq.add(new Triplet(0,-1,0));
        while(pq.size()!=0){
            Triplet front=pq.remove();
            int node=front.node;
            int par=front.par;
            int wgt=front.wgt;
            if(!visited[node]) sum+=wgt;
            visited[node]=true;
            for(Pair ele:adj.get(node)){
                if(!visited[ele.node]) pq.add(new Triplet(ele.node,node,ele.wgt));
            }
        }
    }
    public int spanningTree(int V, int[][] edges) {
         PriorityQueue<Triplet>pq=new PriorityQueue<>();
         boolean[] visited=new boolean[V];
         ArrayList<ArrayList<Pair>>adj=new ArrayList<>();
         
         for(int i=0;i<V;i++){
             adj.add(new ArrayList<>());
         }
         
         for(int i=0;i<edges.length;i++){
             int a=edges[i][0];
             int b=edges[i][1];
             int c=edges[i][2];
             adj.get(a).add(new Pair(b,c));
             adj.get(b).add(new Pair(a,c));
         }
         sum=0;
         minspan(visited,adj,V,pq);
         return sum;
    }
}
