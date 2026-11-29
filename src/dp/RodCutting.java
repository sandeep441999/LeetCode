package dp;

public class RodCutting {
    public int cutRod(int[] price) {
        // code here
        int N = price.length;
        int[][] dp = new int[N + 1][N + 1];
        // for(int i=0; i<N; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(N-1, N, price, dp);

        for (int i = 1; i <= N; i++) {
            for (int n = 1; n <= N; n++) {
                int pick = Integer.MIN_VALUE;

                // int len = i+1;
                int len = i;

                if (n - len >= 0) {
                    pick = price[i - 1] + dp[i][n - len];
                }

                int notPick = dp[i - 1][n];

                dp[i][n] = Math.max(pick, notPick);
            }
        }
        return dp[N][N];
    }

    public int f(int i, int n, int[] price, int[][] dp) {

        if (i < 0)
            return 0;

        if (dp[i][n] != -1)
            return dp[i][n];

        int pick = Integer.MIN_VALUE;

        int len = i + 1;

        if (n - len >= 0) {
            pick = price[i] + f(i, n - len, price, dp);
        }

        int notPick = f(i - 1, n, price, dp);

        return dp[i][n] = Math.max(pick, notPick);
    }
}
