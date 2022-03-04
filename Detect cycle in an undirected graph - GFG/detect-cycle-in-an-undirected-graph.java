// { Driver Code Starts
import java.util.*;
import java.lang.*;
import java.io.*;
class GFG {
    public static void main(String[] args) throws IOException {
        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String[] s = br.readLine().trim().split(" ");
            int V = Integer.parseInt(s[0]);
            int E = Integer.parseInt(s[1]);
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) adj.add(i, new ArrayList<Integer>());
            for (int i = 0; i < E; i++) {
                String[] S = br.readLine().trim().split(" ");
                int u = Integer.parseInt(S[0]);
                int v = Integer.parseInt(S[1]);
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
            Solution obj = new Solution();
            boolean ans = obj.isCycle(V, adj);
            if (ans)
                System.out.println("1");
            else
                System.out.println("0");
        }
    }
}// } Driver Code Ends


class Solution {
    // Function to detect cycle in an undirected graph.
    public boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] isVisited = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(!isVisited[i]) {
                if(isCyclic(i, isVisited, adj)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private boolean isCyclic(int node, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {
        final int noParent = -1;
        return bfs(node, noParent, isVisited, adj);
    }
    
    private boolean dfs(int node, int parent, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {
        isVisited[node] = true;
        
        for(Integer neighbour : adj.get(node)) {
            if(!isVisited[neighbour]) {
                if(dfs(neighbour, node, isVisited, adj)) return true;
            } else if(neighbour != parent) {
                return true;
            }
        }
        
        return false;
    }
    
    class Pair {
        int node; 
        int parent;
        Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    }
    
    private boolean bfs(int node, int parent, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {
        Queue<Pair> q = new LinkedList<>();
        
        q.add(new Pair(node, parent));
        isVisited[node] = true;
        
        while(!q.isEmpty()) {
            node = q.peek().node;
            parent = q.peek().parent;
            q.remove();
            
            for(Integer neighbour : adj.get(node)) {
                if(!isVisited[neighbour]) {
                    q.add(new Pair(neighbour, node));
                    isVisited[neighbour] = true;
                } else if(neighbour != parent) {
                    return true;
                }
            }
        }
        
        return false;
    }
}