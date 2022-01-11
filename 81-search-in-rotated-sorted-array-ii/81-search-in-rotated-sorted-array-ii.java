class Solution {
    public boolean search(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        
        while(start <= end) {
            int mid = start + (end - start) / 2;
            
            if(arr[mid] == target) {
                return true;
            }
            
            if(arr[mid] == arr[start] && arr[mid] == arr[end]) {
                start++;
                end--;
            } else if(arr[start] <= arr[mid]) {      //left half sorted
                
                if(target >= arr[start] && target <= arr[mid])
                    end = mid;
                else 
                    start = mid + 1;
                
            } else if(arr[end] >= arr[mid]) {        //right half sorted
                
                if(target >= arr[mid] && target <= arr[end])
                    start = mid + 1;
                else
                    end = mid;
                
            } 
        }
        return false;
    }
    
    
    public int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        
        while(start <= end) {
            int mid = start + (end - start) / 2;
            
            if((mid < end) && (arr[mid] > arr[mid + 1])) {
                return mid;
            } else if((mid > start) && (arr[mid] < arr[mid - 1])) {
              return mid - 1;  
            } else if(arr[start] >= arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        
        return -1;
    }
}