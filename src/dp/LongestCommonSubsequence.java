package dp;

public class LongestCommonSubsequence {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(), m = text2.length();

        // int[][] dp = new int[n][m];

        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int len = 0;
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    len = 1 + dp[i - 1][j - 1];
                } else {
                    len = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }

                dp[i][j] = len;
            }
        }

        // return f(n-1, m-1, text1, text2, dp);

        return dp[n][m];
    }

    public int f(int i, int j, String text1, String text2, int[][] dp) {

        if (i < 0 || j < 0)
            return 0;

        if (dp[i][j] != -1)
            return dp[i][j];

        int len = 0;
        if (text1.charAt(i) == text2.charAt(j)) {
            len = 1 + f(i - 1, j - 1, text1, text2, dp);
        } else {
            len = Math.max(f(i - 1, j, text1, text2, dp), f(i, j - 1, text1, text2, dp));
        }

        return dp[i][j] = len;
    }
}
