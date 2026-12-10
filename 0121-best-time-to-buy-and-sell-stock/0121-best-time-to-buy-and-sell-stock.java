class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit = 0;
        int min = prices[0];
        for (int i = 0; i < prices.length - 1; i++) {
            min = Math.min(min, prices[i]);
            if (prices[i + 1] > min) {
                int p = prices[i + 1] - min;
                maxprofit = Math.max(p, maxprofit);
            }
        }
        return maxprofit;
    }
}
