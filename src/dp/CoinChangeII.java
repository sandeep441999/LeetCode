package dp;

public class CoinChangeII {
    public int change(int amount, int[] coins) {
        int n = coins.length;

        // int[][] dp = new int[n][amount+1];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }

        // return f(n-1, amount, coins, dp);

        int[][] dp = new int[n + 1][amount + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i <= n; i++) {
            for (int a = 1; a <= amount; a++) {
                int pick = 0;
                if (a - coins[i - 1] >= 0) {
                    pick = dp[i][a - coins[i - 1]];
                }
                int notPick = dp[i - 1][a];

                dp[i][a] = pick + notPick;
            }
        }

        return dp[n][amount];
    }

    public int f(int i, int amount, int[] coins, int[][] dp) {

        if (amount == 0)
            return 1;

        if (i < 0)
            return 0;

        if (dp[i][amount] != -1) {
            return dp[i][amount];
        }

        int pick = 0;
        if (amount - coins[i] >= 0) {
            pick = f(i, amount - coins[i], coins, dp);
        }
        int notPick = f(i - 1, amount, coins, dp);

        return dp[i][amount] = pick + notPick;
    }
}
