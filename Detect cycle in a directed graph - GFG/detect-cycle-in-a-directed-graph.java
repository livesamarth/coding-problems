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
        boolean[] recursionStack = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(cyclicUtil(i, isVisited, recursionStack, adj)) return true;
        }
        
        return false;
    }
    
    public boolean cyclicUtil(int V, boolean[] isVisited, boolean[] recursionStack, ArrayList<ArrayList<Integer>> adj) {
        // isCyclic only if recursionStack is true
        if(recursionStack[V]) return true;
        
        if(isVisited[V]) return false;
        
        isVisited[V] = true;
        // before checking if children are cyclic push vertex to recursionStack 
        // so if any backedge is there could be caught in recursion
        recursionStack[V] = true;
        
        List<Integer> children = adj.get(V);
        for(Integer i : children) {
            if(cyclicUtil(i, isVisited, recursionStack, adj)) return true;
        }
        
        // remove vertex from recursionStack
        recursionStack[V] = false;
        
        return false;
    }
}