package dp;

public class EditDistance {
    public int minDistance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // int[][] dp = new int[n][m];
        // for(int i=0; i<n; i++) {
        // Arrays.fill(dp[i], -1);
        // }
        // return f(n-1, m-1, s1, s2, dp);

        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }
        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int equal = Integer.MAX_VALUE, insert = Integer.MAX_VALUE, delete = Integer.MAX_VALUE,
                        replace = Integer.MAX_VALUE;

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    equal = dp[i - 1][j - 1];
                } else {
                    // insert
                    insert = 1 + dp[i][j - 1];
                    // delete
                    delete = 1 + dp[i - 1][j];
                    // replace
                    replace = 1 + dp[i - 1][j - 1];
                }

                dp[i][j] = Math.min(equal, Math.min(insert, Math.min(delete, replace)));
            }
        }
        return dp[n][m];
    }

    public int f(int i, int j, String s1, String s2, int[][] dp) {

        if (j < 0) {
            return i >= 0 ? i + 1 : 0;
        }
        if (i < 0) {
            return j >= 0 ? j + 1 : 0;
        }

        if (dp[i][j] != -1)
            return dp[i][j];

        int equal = Integer.MAX_VALUE, insert = Integer.MAX_VALUE, delete = Integer.MAX_VALUE,
                replace = Integer.MAX_VALUE;

        if (s1.charAt(i) == s2.charAt(j)) {
            equal = f(i - 1, j - 1, s1, s2, dp);
        } else {
            // insert
            insert = 1 + f(i, j - 1, s1, s2, dp);
            // delete
            delete = 1 + f(i - 1, j, s1, s2, dp);
            // replace
            replace = 1 + f(i - 1, j - 1, s1, s2, dp);
        }

        return dp[i][j] = Math.min(equal, Math.min(insert, Math.min(delete, replace)));
    }
}
