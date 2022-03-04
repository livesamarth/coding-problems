// { Driver Code Starts
import java.util.*;
import java.lang.*;
import java.io.*;
class GFG
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while(T-->0)
        {
            String[] S = br.readLine().trim().split(" ");
            int V = Integer.parseInt(S[0]);
            int E = Integer.parseInt(S[1]);
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for(int i = 0; i < V; i++){
                adj.add(new ArrayList<Integer>());
            }
            for(int i = 0; i < E; i++){
                String[] s = br.readLine().trim().split(" ");
                int u = Integer.parseInt(s[0]);
                int v = Integer.parseInt(s[1]);
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
            Solution obj = new Solution();
            boolean ans = obj.isBipartite(V, adj);
            if(ans)
                System.out.println("1");
            else System.out.println("0");
       }
    }
}// } Driver Code Ends


class Solution
{
    public boolean isBipartite(int V, ArrayList<ArrayList<Integer>>adj)
    {
        int[] color = new int[V];
        
        for(int i = 0; i < V; i++) {
            if(color[i] == 0) {
                if(!checkBipartite(i, color, adj)) return false;
            }
        }
        
        return true;
    }
    
    private boolean checkBipartite(int node, int[] color, ArrayList<ArrayList<Integer>> adj) {
        return dfs(node, color, adj);
    }
    
    private boolean bfs(int node, int[] color, ArrayList<ArrayList<Integer>> adj) {
        Queue<Integer> q = new LinkedList<>();
        // add node to queue and mark initial color
        q.add(node);
        color[node] = 1;
        
        while(!q.isEmpty()) {
            node = q.poll();
            
            for(Integer neighbour : adj.get(node)) {
                if(color[neighbour] == 0) {
                    q.add(neighbour);
                    color[neighbour] = color[node] * -1;
                } else if(color[neighbour] == color[node]) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean dfs(int node, int[] color, ArrayList<ArrayList<Integer>> adj) {
        // Since initial node is not color, color it. 
        // This case will only run for first node of each component.
        if(color[node] == 0) 
            color[node] = 1;
            
        for(Integer neighbour : adj.get(node)) {
            if(color[neighbour] == 0) {
                color[neighbour] = color[node] * -1;
                if(!dfs(neighbour, color, adj))
                    return false;
            } else if(color[neighbour] == color[node]) {
                return false;
            }
        }
        
        return true;
    }
}