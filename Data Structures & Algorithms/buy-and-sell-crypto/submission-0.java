class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int lowPrice = prices[0];


       for (int i = 0; i < prices.length; i++) {
        if (prices[i] < lowPrice) {
            lowPrice = prices[i];

        }

        if (maxProfit < prices[i] - lowPrice) {
            maxProfit = prices[i] - lowPrice;
        }

       }
       return maxProfit;
    }
}

