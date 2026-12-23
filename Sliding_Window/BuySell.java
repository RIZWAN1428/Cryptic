package Sliding_Window;

public class BuySell {
    public int maxProfit(int[] prices) {
        
        int minSoFar = prices[0];
        int maxProfit = 0;

        for (int i=0; i< prices.length; i++)
        {   
            if(prices[i] < minSoFar)
            {
                minSoFar = prices[i];
            }
            else{
                int profit = prices[i] - minSoFar;
                maxProfit = Math.max(maxProfit, profit);
            }

        }

        return maxProfit;
    }
    // O(n) time, O(1) space,

    static void test(int got, int expected) {
    String tag = (got == expected) ? "PASS" : "FAIL";
    System.out.println(tag + " | got=" + got + ", expected=" + expected);
}
    public static void main(String[] args)
    {
        int[] prices = {10,1,5,6,7,1};
        BuySell bs =new BuySell();
        // int result = bs.maxProfit(prices);
        // System.out.println(result);
        // System.out.println(bs.maxProfit(new int[]{10, 1, 5, 6, 7, 1})); // expect 6
        // System.out.println(bs.maxProfit(new int[]{10, 8, 7, 5, 2}));    // expect 0
        test(bs.maxProfit(new int[]{10, 1, 5, 6, 7, 1}), 6);
        test(bs.maxProfit(new int[]{10, 8, 7, 5, 2}), 0);
    }

    
}

