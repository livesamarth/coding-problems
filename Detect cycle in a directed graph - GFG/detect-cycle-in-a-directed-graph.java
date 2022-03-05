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
        boolean[] isVisited = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(!isVisited[i])
                if(checkCycle(i, isVisited, adj)) 
                    return true;
        }
        
        return false;
    }
    
    private boolean checkCycle(int node, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {
        boolean[] recursionStack = new boolean[isVisited.length];
        
        return dfsCycle(node, isVisited, recursionStack, adj);
    }
    
    public boolean dfsCycle(int node, boolean[] isVisited, boolean[] recursionStack, ArrayList<ArrayList<Integer>> adj) {
        // isCyclic only if recursionStack is true
        if(recursionStack[node]) return true;
        
        if(isVisited[node]) return false;
        
        isVisited[node] = true;
        // before checking if children are cyclic push vertex to recursionStack 
        // so if any backedge is there could be caught in recursion
        recursionStack[node] = true;
        
        for(Integer neighbour : adj.get(node)) {
            if(dfsCycle(neighbour, isVisited, recursionStack, adj)) return true;
        }
        
        // remove vertex from recursionStack
        recursionStack[node] = false;
        
        return false;
    }
}