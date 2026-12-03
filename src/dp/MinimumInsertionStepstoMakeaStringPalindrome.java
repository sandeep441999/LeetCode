package dp;

public class MinimumInsertionStepstoMakeaStringPalindrome {
    public int minInsertions(String s1) {
        int n = s1.length();
        String s2 = new StringBuilder(s1).reverse().toString();
        // int[][] dp = new int[n][n];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return s.length() - f(n-1, n-1, s, s2, dp);

        // int[][] dp = new int[n+1][n+1];

        int[] prev = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                int len = 0;
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    len = 1 + prev[j - 1];
                } else {
                    len = Math.max(prev[j], cur[j - 1]);
                }

                cur[j] = len;
            }
            prev = cur;
        }

        return n - prev[n];
    }

    public int f(int i, int j, String s1, String s2, int[][] dp) {
        if (i < 0 || j < 0)
            return 0;

        if (dp[i][j] != -1)
            return dp[i][j];

        int len = 0;
        if (s1.charAt(i) == s2.charAt(j)) {
            len = 1 + f(i - 1, j - 1, s1, s2, dp);
        } else {
            len = Math.max(f(i - 1, j, s1, s2, dp), f(i, j - 1, s1, s2, dp));
        }

        return dp[i][j] = len;
    }
}
