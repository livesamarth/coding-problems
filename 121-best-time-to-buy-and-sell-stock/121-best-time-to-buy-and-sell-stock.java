class Solution {
    public int maxProfit(int[] prices) {
        int[] difference = new int[prices.length];
        int currentMax = Integer.MIN_VALUE;
        int maxValue = Integer.MIN_VALUE;
        
        for(int i = prices.length - 1; i >= 0; i--) {
            if(prices[i] > currentMax)  {
                currentMax = prices[i];
            }   
            
            difference[i] = currentMax - prices[i];
            maxValue = Math.max(maxValue, difference[i]);
        }
        
        return maxValue;
    }
}