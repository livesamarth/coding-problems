class Solution {
    public int search(int[] arr, int target) {
        // return binarySearchRecursive(arr, 0, arr.length - 1, target);
        int start = 0;
        int end = arr.length - 1;
        
        while(start <= end) {
            int mid = start + (end - start) / 2;
            
            if(arr[mid] == target)
                return mid;
            else if(arr[start] < arr[mid] && target >= arr[start] && target <= arr[mid])
                end = mid - 1;
            else if(arr[mid] < arr[end] && target >= arr[mid] && target <= arr[end])
                start = mid + 1;
            else if(arr[start] > arr[mid])
                end = mid - 1;
            else if(arr[mid] > arr[end])
                start = mid + 1;
            else return -1;
        }
        
        return -1;
        
    }
    
    public int binarySearchRecursive(int[] arr, int start, int end, int target) {
        
        if(start > end)
            return -1;
        
        int mid = start + (end - start) / 2;
        
        if(arr[mid] == target)
            return mid;
        
        if(arr[start] <= arr[mid] && target >= arr[start] && target <= arr[mid])
            return binarySearchRecursive(arr, start, mid - 1, target);
        
        else if(arr[mid] <= arr[end] && target >= arr[mid] && target <= arr[end])
            return binarySearchRecursive(arr, mid + 1, end, target);
        
        else if(arr[start] > arr[mid])
            return binarySearchRecursive(arr, start, mid - 1, target);
        
        else if(arr[mid] > arr[end])
            return binarySearchRecursive(arr, mid + 1, end, target);
        
        return -1;
    }
}