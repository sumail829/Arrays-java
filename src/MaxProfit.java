import java.util.*;

//int[] prices={1.3.5.6.7.2.3}


class MaxProfit {
    static int maxProfit(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int j = 1; j < prices.length; j++) {

            if (prices[j] < minPrice) {
                minPrice = prices[j];
            } else {
                int diff = prices[j] - minPrice;

                if (diff > maxProfit) {
                    maxProfit = diff;
                }
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int arr[] = {3, 1, 2, 6, 8, 9};
        maxProfit(arr);
    }

}
