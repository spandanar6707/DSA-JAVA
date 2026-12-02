class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int maxprofit = 0;
        for(int num : prices){
            int profit = 0;
            if(num < min){
                min = num;
            }
            profit = num - min;
            maxprofit = Math.max(profit,maxprofit);
        }
        return maxprofit;
    }
}