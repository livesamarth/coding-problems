// { Driver Code Starts
//Initial Template for Java

import java.io.*;
import java.util.*; 

class GFG{
    public static void main(String args[]) throws IOException { 
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t>0)
        {
            int N = sc.nextInt();
            int M[][] = new int[N][N];
            for(int i=0; i<N; i++)
            {
                for(int j=0; j<N; j++)
                {
                    M[i][j] = sc.nextInt();
                }
            }
            System.out.println(new Solution().celebrity(M,N));
            t--;
        }
    } 
} // } Driver Code Ends


//User function Template for Java


class Solution
{ 
    //Function to find if there is a celebrity in the party or not.
    int celebrity(int M[][], int n)
    {
        int celeb = -1;
    	Stack<Integer> stack = new Stack<>();
    	
    	// insert all persons in stack
    	for(int i = 0; i < n; ++i) {
    	    stack.push(i);
    	}
    	
    	while(!(stack.size() == 1)) {
    	    int p1 = stack.pop();
    	    int p2 = stack.pop();
    	    
    	    if(checkP1KnowsP2(M, p1, p2)) {
    	        stack.push(p2);
    	    } else if(checkP1KnowsP2(M, p2, p1)) {
    	        stack.push(p1);
    	    }
    	}
    	
    	celeb = stack.pop();
    	
    	for(int i = 0; i < n; i++) {
    	    if(M[celeb][i] == 1) {
    	        return -1;
    	    }
    	    
    	    if(i != celeb && M[i][celeb] == 0) {
    	        return -1;
    	    }
    	}
    	
    	return celeb;
    }
    
    boolean checkP1KnowsP2(int[][] party, int p1, int p2) {
        return party[p1][p2] == 1;
    }
}