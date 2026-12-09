package dp;

public class BestTimetoBuyandSellStockIV {
    public int maxProfit(int K, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n + 1][2][K + 1];
        // for(int i=0; i<n; i++) {
        // for(int j = 0; j<2; j++) {
        // Arrays.fill(dp[i][j], -1);
        // }
        // }
        // return f(0, 1, k, prices, n, dp);
        for (int i = n - 1; i >= 0; i--) {
            for (int buy = 0; buy < 2; buy++) {
                for (int k = 1; k <= K; k++) {
                    int profit = 0;
                    if (buy == 1) {
                        profit = Math.max(-prices[i] + dp[i + 1][0][k], dp[i + 1][1][k]);
                    } else {
                        profit = Math.max(prices[i] + dp[i + 1][1][k - 1], dp[i + 1][0][k]);
                    }

                    dp[i][buy][k] = profit;
                }
            }
        }
        return dp[0][1][K];
    }

    public int f(int i, int buy, int k, int[] prices, int n, int[][][] dp) {
        if (i == n || k == 0)
            return 0;

        if (dp[i][buy][k] != -1)
            return dp[i][buy][k];
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(-prices[i] + f(i + 1, 0, k, prices, n, dp), f(i + 1, 1, k, prices, n, dp));
        } else {
            profit = Math.max(prices[i] + f(i + 1, 1, k - 1, prices, n, dp), f(i + 1, 0, k, prices, n, dp));
        }

        return dp[i][buy][k] = profit;
    }
}
