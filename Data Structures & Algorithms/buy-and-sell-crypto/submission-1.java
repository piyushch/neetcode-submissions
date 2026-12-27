class Solution {
    public int maxProfit(int[] prices) {
        int p=0;
        
        int b =0;
        int s =1;
        while (s<=prices.length-1)
        {
            p=Math.max(p,prices[s]-prices[b]);
            if(prices[b]>prices[s]){
                b=s;
            }
             s++;
            
           
        }
        return p;
    }
}
