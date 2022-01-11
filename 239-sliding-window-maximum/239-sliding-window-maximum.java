class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        ArrayList<Integer> result = new ArrayList<>();
        Deque<Integer> list = new LinkedList<>();
        
        // check array length 
        if(arr.length > 0) {
            
            //check array length greater than window
            if(arr.length < k)
                return arr;
            
            for(int i = 0; i < k; i++) {
                //remove all lesser indexes
                while(!list.isEmpty() && arr[i] >= arr[list.peekLast()]) {
                    list.removeLast();
                }
                
                list.addLast(i);
            }
            
            for(int i = k; i < arr.length; i++) {
                result.add(arr[list.peek()]);
                
                //remove all indexes not in window
                while(!list.isEmpty() && list.peek() <= i - k) {
                    list.removeFirst();
                }
                
                //remove all lesser indexes
                while(!list.isEmpty() && arr[i] >= arr[list.peekLast()]) {
                    list.removeLast();
                }
                
                list.addLast(i);
            }
            
            result.add(arr[list.peek()]);
            int[] res = result.parallelStream().mapToInt(i -> i).toArray();
            return res;
            
        } else {
            return arr;
        }
    }
}