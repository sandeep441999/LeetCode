package dp;

public class UnBoundKnapsack {
    public int knapSack(int val[], int wt[], int capacity) {
        // code here
        int n = wt.length;
        int[][] dp = new int[n][capacity + 1];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(n-1, capacity, val, wt, dp);
        for (int i = 0; i < n; i++) {
            for (int w = 0; w <= capacity; w++) {
                int pick = Integer.MIN_VALUE;

                if (w - wt[i] >= 0) {
                    pick = val[i] + f(i, w - wt[i], val, wt, dp);
                }

                int notPick = f(i - 1, w, val, wt, dp);

                dp[i][w] = Math.max(pick, notPick);
            }
        }

        return dp[n - 1][capacity];
    }

    public int f(int i, int w, int[] val, int[] wt, int[][] dp) {

        if (i < 0) {
            return 0;
        }

        if (dp[i][w] != -1)
            return dp[i][w];

        int pick = Integer.MIN_VALUE;

        if (w - wt[i] >= 0) {
            pick = val[i] + f(i, w - wt[i], val, wt, dp);
        }

        int notPick = f(i - 1, w, val, wt, dp);

        return dp[i][w] = Math.max(pick, notPick);
    }
}
