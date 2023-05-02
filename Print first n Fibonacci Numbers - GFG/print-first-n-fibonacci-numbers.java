//{ Driver Code Starts
//Initial Template for Java


/*package whatever //do not write package name here */

import java.io.*;
import java.util.*;
class GFG {
	public static void main (String[] args) {
	    
	    //taking input using Scanner class
		Scanner sc=new Scanner(System.in);
		
		//taking total count of testcases
		int t=sc.nextInt();
		
		while(t-->0)
		{
		    //taking total number of elements
		    int n=sc.nextInt();
		    
		    //calling printFibb() method
		    long[] res = new Solution().printFibb(n);
		    
		    //printing the elements of the array
		    for (int i = 0; i < res.length; i++)
		        System.out.print (res[i]+" ");
		    System.out.println();
		}
	}
}
// } Driver Code Ends


//User function Template for Java


class Solution
{
    //Function to return list containing first n fibonacci numbers.
    public static long[] printFibb(int n) 
    {
        long[] result = new long[n];
        getFibonacci(result, n);
        return result;
    }
    
    public static long getFibonacci(long[] result, int n) {
        if(n == 0) {
            return n;
        }
        
        if(n < 0) {
            return 1;
        }
        
        if(result[n - 1] != 0) {
            return result[n - 1];
        }
        
        result[n - 1] = getFibonacci(result, n - 1) + getFibonacci(result, n - 2);
        
        return result[n - 1];
    }
}