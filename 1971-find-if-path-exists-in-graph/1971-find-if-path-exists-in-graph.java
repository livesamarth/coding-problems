class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> graph = createGraph(edges, n);
        boolean[] isVisited = new boolean[n];
        return dfs(graph, isVisited, source, destination);
    }
    
    private List<List<Integer>> createGraph(int[][] edges, int size) {
        List<List<Integer>> graph = new ArrayList<>();
        
        for(int i = 0; i < size; i++) {
            graph.add(new ArrayList<>());
        }
        
        for(int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        
        return graph;
    }
    
    private boolean dfs(List<List<Integer>> graph, boolean[] isVisited, int source, int destination) {
        if(source == destination) {
            return true;
        }    
        
        isVisited[source] = true;
        
        for(int edge : graph.get(source)) {
            if(isVisited[edge] == false && dfs(graph, isVisited, edge, destination))
                return true;
        }
        
        return false;
    }
}