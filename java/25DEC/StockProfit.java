public class StockProfit {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

        int min = prices[0];
        int profit = 0;
        int buy = 0;
        int sell = 0;

        for (int i = 1; i < prices.length; i++) {

            int currentProfit = prices[i] - min;

            if (currentProfit > profit) {
                profit = currentProfit;
                buy = min;
                sell = prices[i];
            }

            if (prices[i] < min) {
                min = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + profit
                + " (Buy @ Rs " + buy + ", Sell @ Rs " + sell + ")");
    }
}