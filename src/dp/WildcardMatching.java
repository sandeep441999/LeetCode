package dp;

public class WildcardMatching {
    public boolean isMatch(String s, String p) {
        int n = s.length(), m = p.length();
        // int[][] dp = new int[n][m];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(n-1, m-1, s, p, dp);

        boolean[][] dp = new boolean[n + 1][m + 1];

        dp[0][0] = true;

        for (int j = 1; j <= m; j++) {
            dp[0][j] = p.charAt(j - 1) == '*' && dp[0][j - 1];
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                boolean possible = false;
                if (s.charAt(i - 1) == p.charAt(j - 1)) {
                    possible = dp[i - 1][j - 1];
                } else {
                    if (p.charAt(j - 1) == '?') {
                        possible = dp[i - 1][j - 1];
                    } else if (p.charAt(j - 1) == '*') {
                        possible = dp[i - 1][j] || dp[i][j - 1];
                    } else {
                        possible = false;
                    }
                }

                dp[i][j] = possible;
            }
        }

        return dp[n][m];
    }

    public boolean f(int i, int j, String s, String p, int[][] dp) {

        if (j < 0) {
            if (i >= 0)
                return false;
            return true;
        }

        if (i < 0) {
            for (int k = 0; k <= j; k++) {
                if (p.charAt(k) != '*')
                    return false;
            }
            return true;
        }

        if (dp[i][j] != -1)
            return dp[i][j] == 1;

        boolean possible = false;
        if (s.charAt(i) == p.charAt(j)) {
            possible = f(i - 1, j - 1, s, p, dp);
        } else {
            if (p.charAt(j) == '?') {
                possible = f(i - 1, j - 1, s, p, dp);
            } else if (p.charAt(j) == '*') {
                possible = f(i - 1, j, s, p, dp) || f(i, j - 1, s, p, dp);
            } else {
                return false;
            }
        }
        dp[i][j] = ((possible == true) ? 1 : 0);

        return possible;
    }
}
