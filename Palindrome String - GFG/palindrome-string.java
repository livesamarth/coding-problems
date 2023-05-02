//{ Driver Code Starts
//Initial Template for Java

import java.io.*;
import java.util.*;

class GFG {
    public static void main(String args[]) throws IOException {
        BufferedReader read =
            new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(read.readLine());
        while (t-- > 0) {
            String S = read.readLine();
            
            Solution ob = new Solution();
            System.out.println(ob.isPalindrome(S));
        }
    }
}
// } Driver Code Ends


//User function Template for Java

class Solution {
    int isPalindrome(String S) {
        return isPalindrome(S, 0, S.length());
    }
    
    int isPalindrome(String s, int idx, int size) {
        if(idx >= size/2) {
            return 1;
        }
        
        if(s.charAt(idx) != s.charAt(size - idx - 1)) {
            return 0;
        }
        
        return isPalindrome(s, idx + 1, size);
    }
};