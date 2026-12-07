package dp;

public class DistinctSubsequences {
    public int numDistinct(String s, String t) {
        int n = s.length(), m = t.length();

        // int[][] dp = new int[n][m];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }

        // return f(n-1, m-1, s, t, dp);

        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int pick = 0;

                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    pick = dp[i - 1][j - 1];
                }

                int notPick = dp[i - 1][j];

                dp[i][j] = pick + notPick;
            }
        }

        return dp[n][m];
    }

    public int f(int i, int j, String s, String t, int[][] dp) {
        if (j < 0)
            return 1;
        if (i < 0) {
            return 0;
        }

        if (dp[i][j] != -1)
            return dp[i][j];

        int pick = 0;

        if (s.charAt(i) == t.charAt(j)) {
            pick = f(i - 1, j - 1, s, t, dp);
        }

        int notPick = f(i - 1, j, s, t, dp);

        return dp[i][j] = pick + notPick;
    }
}
