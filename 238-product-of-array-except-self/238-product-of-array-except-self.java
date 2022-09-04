class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        int runningMultiplication = 1;
        int zeroCount = 0;
        
        for(int element : nums) {
            if(element == 0) {
                zeroCount++;
                continue;
            }
            runningMultiplication *= element;
        }
        
        if(zeroCount > 1) {
            return answer;
        }   
        else if(zeroCount == 1) {
            for(int i = 0; i < nums.length; i++) {
                if(nums[i] == 0) {
                    answer[i] = runningMultiplication;
                }
            }   
        } else {
            for(int i = 0; i < nums.length; i++) {
                answer[i] = runningMultiplication / nums[i];
            }
        }
        
        return answer;
    }
    
    
    private int divide(int dividend, int divisor) {
        if(divisor == 0) {
            return dividend;
        }
        
        int answer = 0;
        while(dividend > 0) {
            answer++;
            dividend -= divisor;
        }
        
        return answer;
    }
}