class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        ArrayList<Integer> result = new ArrayList<>();
        
        Deque<Integer> list = new LinkedList<>();
        
        // check array length 
        if(arr.length > 0) {
            
            //check array length greater than window
            if(arr.length < k)
                return new int[]{};
            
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
            int[] res = new int[result.size()];
            for(int j = 0; j < result.size(); j++) {
                res[j] = result.get(j);
            }
            return res;
            
        } else {
            return new int[]{};
        }
    }
}