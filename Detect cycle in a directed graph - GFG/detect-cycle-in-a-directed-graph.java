// { Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

class DriverClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            int V = sc.nextInt();
            int E = sc.nextInt();
            for (int i = 0; i < V + 1; i++)
                list.add(i, new ArrayList<Integer>());
            for (int i = 0; i < E; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                list.get(u).add(v);
            }
            if (new Solution().isCyclic(V, list) == true)
                System.out.println("1");
            else
                System.out.println("0");
        }
    }
}// } Driver Code Ends


/*Complete the function below*/

class Solution {
    // Function to detect cycle in a directed graph.
    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        
        return checkCycleBFS(V, adj);
    }
    
    private boolean checkCycleDFS(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] recursionStack = new boolean[V];
        boolean[] isVisited = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(!isVisited[i])
                if(dfsCycle(i, isVisited, recursionStack, adj)) 
                    return true;
        }
         
        return false;
    }
    
    private boolean dfsCycle(int node, boolean[] isVisited, boolean[] recursionStack, ArrayList<ArrayList<Integer>> adj) {
        isVisited[node] = true;
        // before checking if children are cyclic push vertex to recursionStack 
        // so if any backedge is there could be caught in recursion
        recursionStack[node] = true;
        
        for(Integer neighbour : adj.get(node)) {
            if(!isVisited[neighbour]) {
                if(dfsCycle(neighbour, isVisited, recursionStack, adj)) return true;
            } else if(recursionStack[neighbour]) {
                return true;
            }
        }
        
        // remove vertex from recursionStack
        recursionStack[node] = false;
        
        return false;
    }
    
    private boolean checkCycleBFS(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] indegree = new int[V];
        
        for(int i = 0; i < V; i++) {
            for(Integer neighbour : adj.get(i)) 
                indegree[neighbour]++;
        }
        
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < V; i++) {
            if(indegree[i] == 0)
                q.add(i);
        }
        
        int count = 0;
        while(!q.isEmpty()) {
            int node = q.poll();
            count++;
            
            for(Integer neighbour : adj.get(node)) {
                indegree[neighbour]--;
                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
        
        // if count == V meaning we found a topo sort and hence it's not cyclic.
        return !(count == V);
    }
}