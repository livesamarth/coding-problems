class Solution {
    public int[] twoSum(int[] A, int val) {
        HashMap<Integer, Integer> set = new HashMap<>();

		set.put(A[0], 0);

		for(int i = 1; i < A.length; i++) {
			if(set.containsKey(val - A[i]))
				return new int[]{set.get(val-A[i]), i};
			else 
				set.put(A[i], i);
		}

		return new int[]{0,0};
    }
}