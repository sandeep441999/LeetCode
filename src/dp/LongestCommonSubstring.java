package dp;

import java.util.Arrays;

public class LongestCommonSubstring {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int n = s1.length(), m = s2.length();
        int[][] dp = new int[n][m];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                ans = Math.max(ans, f(i, j, s1, s2, dp));
            }
        }
        return ans;
        // int[][] dp = new int[n+1][m+1];
        // int ans= 0;

        // for(int i=1; i<=n; i++) {
        // for(int j=1; j<=m; j++) {
        // if(s1.charAt(i-1) == s2.charAt(j-1)) {
        // dp[i][j] = 1+dp[i-1][j-1];
        // ans = Math.max(ans, dp[i][j]);
        // } else {
        // dp[i][j] = 0;
        // }
        // }
        // }
        // return ans;
    }

    public int f(int i, int j, String s1, String s2, int[][] dp) {
        if (i < 0 || j < 0)
            return 0;

        if (dp[i][j] != -1)
            return dp[i][j];

        int len = 0;

        if (s1.charAt(i) == s2.charAt(j)) {
            len = 1 + f(i - 1, j - 1, s1, s2, dp);
        }

        return dp[i][j] = len;
    }
}
