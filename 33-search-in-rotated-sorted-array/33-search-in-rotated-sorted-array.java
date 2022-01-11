class Solution {
    public int search(int[] nums, int target) {
        return binarySearch(nums, 0, nums.length - 1, target);
    }
    
    public int binarySearch(int[] arr, int start, int end, int target) {
        
        if(start > end)
            return -1;
        
        int mid = start + (end - start) / 2;
        
        if(arr[mid] == target)
            return mid;
        
        if(arr[start] <= arr[mid] && target >= arr[start] && target <= arr[mid])
            return binarySearch(arr, start, mid - 1, target);
        
        else if(arr[mid] <= arr[end] && target >= arr[mid] && target <= arr[end])
            return binarySearch(arr, mid + 1, end, target);
        
        else if(arr[start] > arr[mid])
            return binarySearch(arr, start, mid - 1, target);
        
        else if(arr[mid] > arr[end])
            return binarySearch(arr, mid + 1, end, target);
        
        return -1;
    }
}