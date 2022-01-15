class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        int[] nge = new int[nums2.length];
        int[] result = new int[nums1.length];
        
        for(int i = nums2.length - 1; i >= 0; i--) {
            if(!stack.isEmpty()) {
                while(!stack.isEmpty() && stack.peek() <= nums2[i]) {
                    stack.pop();
                }
            }
            
            if(stack.isEmpty()) {
                nge[i] = -1;
            } else {
                nge[i] = stack.peek();
            }
            
            stack.push(nums2[i]);
            map.put(nums2[i], i);
        }
        
        for(int i = 0; i < nums1.length; i++) {
            if(map.containsKey(nums1[i])) {
                result[i] = nge[map.get(nums1[i])];
            }
        }
        
        return result;
    }
}