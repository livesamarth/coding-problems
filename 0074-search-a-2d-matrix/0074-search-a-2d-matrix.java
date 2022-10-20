class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        // think of matrix as a flat array and use binary search
        int start = 0;
        int end = rows * cols - 1;
        
        while(start <= end) {
            int mid = (start + end) / 2;
            // convert to row & col
            int row = mid / cols;
            int col = mid % cols;
            
            if(matrix[row][col] < target) {
                start = mid + 1;
            } else if(matrix[row][col] > target) {
                end = mid - 1;
            } else {
                return true;
            }
        }
        
        return false;
    }
}