// { Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader read =
            new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(read.readLine());

        while (t-- > 0) {
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            String st[] = read.readLine().trim().split("\\s+");
            int edg = Integer.parseInt(st[0]);
            int nov = Integer.parseInt(st[1]);

            for (int i = 0; i < nov + 1; i++)
                list.add(i, new ArrayList<Integer>());

            int p = 0;
            for (int i = 1; i <= edg; i++) {
                String s[] = read.readLine().trim().split("\\s+");
                int u = Integer.parseInt(s[0]);
                int v = Integer.parseInt(s[1]);
                list.get(u).add(v);
            }

            int[] res = new Solution().topoSort(nov, list);

            if (check(list, nov, res) == true)
                System.out.println("1");
            else
                System.out.println("0");
        }
    }
    static boolean check(ArrayList<ArrayList<Integer>> list, int V, int[] res) {
        
        if(V!=res.length)
        return false;
        
        int[] map = new int[V];
        for (int i = 0; i < V; i++) {
            map[res[i]] = i;
        }
        for (int i = 0; i < V; i++) {
            for (int v : list.get(i)) {
                if (map[i] > map[v]) return false;
            }
        }
        return true;
    }
}
// } Driver Code Ends


/*Complete the function below*/


class Solution
{
    //Function to return list containing vertices in Topological order. 
    static int[] topoSort(int V, ArrayList<ArrayList<Integer>> adj) 
    {
        return bfsTopoSort(V, adj);
    }
    
    private static int[] dfsTopoSort(int V, ArrayList<ArrayList<Integer>> adj) {
        Stack<Integer> stack = new Stack<>();
        boolean[] isVisited = new boolean[V];
        
        for(int i = 0; i < V; i++) {
            if(!isVisited[i]) {
                dfs(i, isVisited, stack, adj);
            }
        }
        
        // fetch sort from stack and reverse
        int[] topoSort = new int[V];
        int index = 0;
        while(!stack.isEmpty()) {
            topoSort[index++] = stack.pop();
        }
        
        return topoSort;
    }
    
    private static void dfs(int node, boolean[] isVisited, Stack<Integer> stack, ArrayList<ArrayList<Integer>> adj) {
        isVisited[node] = true;
        
        for(Integer neighbour : adj.get(node)) {
            if(!isVisited[neighbour])
                dfs(neighbour, isVisited, stack, adj);
        }
        
        stack.push(node);
    }
    
    private static int[] bfsTopoSort(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] topoSort = new int[V];
        int index = 0;
        
        // calculate indegree for all nodes
        int[] indegree = new int[V];
        for(int i = 0; i < V; i++) {
            for(Integer neighbour : adj.get(i)) {
                indegree[neighbour]++;
            }
        }
        
        // find nodes with indegree 0
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < V; i++) {
            if(indegree[i] == 0)
                q.add(i);
        }
        
        while(!q.isEmpty()) {
            int node = q.poll();
            topoSort[index++] = node;
            
            for(Integer neighbour : adj.get(node)) {
                // reduce indegree for all neighbours by 1 and if becomes zero, add to Q
                indegree[neighbour]--;
                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }
        
        return topoSort;
    }
    
}
