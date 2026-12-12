class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buy = prices[0];
        for (int p : prices) {
            int profit = p-buy;
            maxProfit = Math.max(profit, maxProfit);
            buy = Math.min(buy, p);
        }
        return maxProfit;
    }
}
