package dp;

public class BestTimetoBuyandSellStockIII {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        // int[][][] dp = new int[n][2][2];
        // for(int i=0; i<n; i++){
        // for(int j=0; j<2; j++) {
        // Arrays.fill(dp[i][j], -1);
        // }
        // }
        // return f(0, 1, 0, prices, dp);

        int[][][] dp = new int[n + 1][2][3];
        for (int i = n - 1; i >= 0; i--) {
            for (int canBuy = 0; canBuy < 2; canBuy++) {
                for (int t = 1; t <= 2; t++) {
                    int profit = 0;
                    if (canBuy == 1) {
                        profit = Math.max(-prices[i] + dp[i + 1][0][t], dp[i + 1][1][t]);
                    } else {
                        profit = Math.max(prices[i] + dp[i + 1][1][t - 1], dp[i + 1][0][t]);
                    }

                    dp[i][canBuy][t] = profit;
                }
            }
        }

        // return Math.max(dp[0][1][1], dp[0][1][2]);
        return dp[0][1][2];
    }

    public int f(int i, int canBuy, int t, int[] prices, int[][][] dp) {
        int n = prices.length;
        if (i == n || t == 2)
            return 0;

        if (dp[i][canBuy][t] != -1)
            return dp[i][canBuy][t];
        int profit = 0;
        if (canBuy == 1) {
            profit = Math.max(-prices[i] + f(i + 1, 0, t, prices, dp), f(i + 1, 1, t, prices, dp));
        } else {
            profit = Math.max(prices[i] + f(i + 1, 1, t + 1, prices, dp), f(i + 1, 0, t, prices, dp));
        }

        return dp[i][canBuy][t] = profit;
    }
}
