package dp;

public class BestTimetoBuyandSellStockII {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        // int[][] dp = new int[n][2];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(0, prices, 1, dp);
        // int[][] dp = new int[n+1][2];
        int[] next = new int[2];
        for (int i = n - 1; i >= 0; i--) {
            int[] cur = new int[2];
            for (int canBuy = 0; canBuy < 2; canBuy++) {
                int profit = 0;
                if (canBuy == 1) {
                    profit = Math.max(-prices[i] + next[0], next[1]);
                } else {
                    profit = Math.max(prices[i] + next[1], next[0]);
                }

                cur[canBuy] = profit;
            }
            next = cur;
        }

        return next[1];
    }

    public int f(int i, int[] prices, int canBuy, int[][] dp) {

        int n = prices.length;
        if (i == n)
            return 0;

        if (dp[i][canBuy] != -1)
            return dp[i][canBuy];

        int profit = 0;
        if (canBuy == 1) {
            profit = Math.max(-prices[i] + f(i + 1, prices, 0, dp), f(i + 1, prices, 1, dp));
        } else {
            profit = Math.max(prices[i] + f(i + 1, prices, 1, dp), f(i + 1, prices, 0, dp));
        }

        return dp[i][canBuy] = profit;
    }
}
