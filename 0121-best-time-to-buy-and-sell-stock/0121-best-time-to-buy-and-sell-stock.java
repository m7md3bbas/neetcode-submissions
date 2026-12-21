class Solution {
    public int maxProfit(int[] prices) {

        if(prices.length ==0 || prices == null) return 0;
    
            int minPrice = prices[0];
            int maxPrice = 0;

        for(int price : prices)
        {
            minPrice = Math.min(minPrice,price);
            maxPrice = Math.max(maxPrice,price -minPrice);
        }

        return maxPrice;
    }
}