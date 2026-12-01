package dp;

public class PrintLongestCommonSubsequence {
    public static String findLCS(int n, int m, String text1, String text2) {
        // Write your code here.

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

        int i = n, j = m;

        StringBuilder res = new StringBuilder();

        while (i > 0 && j > 0) {
            if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                res.append(text1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return res.reverse().toString();

    }
}
