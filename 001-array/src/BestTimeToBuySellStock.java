public class BestTimeToBuySellStock {

    public static void main(String[] args) {

        int[] array1 = {1, 2, 3, 4, 5, 6, 7};
        int[] array2 = {7, 6, 5, 4, 3, 2, 1};

        System.out.println(maxProfitBruteForce(array1));
        System.out.println(maxProfitBruteForce(array2));

        System.out.println("-------------------------------");
        System.out.println(maxProfitOnePassMinPassTrackingApproach(array1));
        System.out.println(maxProfitOnePassMinPassTrackingApproach(array2));

    }

    public static int maxProfitBruteForce(int[] prices){
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            for (int j = i + 1; j < prices.length; j++) {
                int currentProfit = prices[j] - prices[i];

                maxProfit = Math.max(maxProfit,currentProfit);
            }
        }

        return maxProfit;
    }


    public static int maxProfitOnePassMinPassTrackingApproach(int[] prices){
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {

            int currentPrice = prices[i];
            int currentProfit = currentPrice - minPrice;

            if(currentPrice < minPrice) {
                minPrice = currentPrice;
            } else if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
            }
        }

        return maxProfit;
    }

}
