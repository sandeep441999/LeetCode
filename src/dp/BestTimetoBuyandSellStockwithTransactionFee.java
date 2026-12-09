package dp;

public class BestTimetoBuyandSellStockwithTransactionFee {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        // int[][] dp = new int[n][2];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(0, 1, fee, prices, n, dp);
        int[][] dp = new int[n + 1][2];
        for (int i = n - 1; i >= 0; i--) {
            for (int buy = 0; buy <= 1; buy++) {
                int profit = 0;

                if (buy == 1) {
                    profit = Math.max(-prices[i] + dp[i + 1][0], dp[i + 1][1]);
                } else {
                    profit = Math.max(prices[i] - fee + dp[i + 1][1], dp[i + 1][0]);
                }

                dp[i][buy] = profit;
            }
        }

        return dp[0][1];
    }

    public int f(int i, int buy, int fee, int[] prices, int n, int[][] dp) {
        if (i == n)
            return 0;
        if (dp[i][buy] != -1)
            return dp[i][buy];
        int profit = 0;

        if (buy == 1) {
            profit = Math.max(-prices[i] + f(i + 1, 0, fee, prices, n, dp), f(i + 1, 1, fee, prices, n, dp));
        } else {
            profit = Math.max(prices[i] - fee + f(i + 1, 1, fee, prices, n, dp), f(i + 1, 0, fee, prices, n, dp));
        }

        return dp[i][buy] = profit;
    }
}
