class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        
        for(Integer element : nums) {
            if(set.contains(element)) {
                return true;
            } else {
                set.add(element);
            }
        }
        
        return false;
        
    }
}