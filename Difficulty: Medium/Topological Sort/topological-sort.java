class Solution {
    public void dfs(int num,ArrayList<Integer>ans,boolean[] visited,ArrayList<ArrayList<Integer>>adj){
        visited[num]=true;
        for(int ele:adj.get(num)){
            if(!visited[ele]) dfs(ele,ans,visited,adj);
        }
        ans.add(num);
    }
    public ArrayList<Integer> topoSort(int V, int[][] edges) {
        ArrayList<Integer>ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0];
            int b=edges[i][1];
            
            adj.get(a).add(b);
        }
        boolean []visited=new boolean[V];
        for(int i=0;i<V;i++) 
            if(!visited[i]) dfs(i,ans,visited,adj);
            
        Collections.reverse(ans);
        return ans;
    }
}