class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit=0; //76431
        int buy=prices[0];
        for(int i=1;i<prices.length;i++){ 
            int profit=0;          
            if(prices[i]>buy){
                profit=prices[i]-buy;

            }
            else if(prices[i]<buy) buy=prices[i]; 
            maxProfit=Math.max(profit,maxProfit);
        }
        return maxProfit;
    }
}
