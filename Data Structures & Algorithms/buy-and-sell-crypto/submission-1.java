class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int buy = 0, sell = 0;
        while(sell < prices.length){
            if(prices[buy] > prices[sell]){
                buy = sell;    
            }
            ans = Math.max(ans, prices[sell] - prices[buy]);
            System.out.println(prices[buy] + " " + prices[sell]);
            sell++;
        }
        return ans;
    }
}
