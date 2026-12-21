package DailyLeetcode;

import java.util.Arrays;

public class Q41_possiblyEquals {
    // vvi recursion string q watch MIK if needed
    // it is also dp string+dp vvi and also hard q


    private int[][][] dp;

    private boolean dfs(int i, int j, int diff, String s1, String s2) {
        // Base case: both strings fully processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Memoization check (offset diff by 1000 so it's never negative)
        if (dp[i][j][diff + 1000] != -1) {
            return dp[i][j][diff + 1000] == 1;
        }

        // Case: Digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num, s1, s2)) {
                    dp[i][j][diff + 1000] = 1;
                    return true;
                }
            }
        }

        // Case: Digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num, s1, s2)) {
                    dp[i][j][diff + 1000] = 1;
                    return true;
                }
            }
        }

        // Case: s1 has extra unmatched characters, consume a letter from s2
        if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        // Case: s2 has extra unmatched characters, consume a letter from s1
        if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        // Case: Both sides balanced, letters must match
        if (diff == 0 && i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, diff, s1, s2)) {
                dp[i][j][diff + 1000] = 1;
                return true;
            }
        }

        dp[i][j][diff + 1000] = 0;
        return false;
    }

    public boolean possiblyEquals(String s1, String s2) {
        dp = new int[s1.length() + 1][s2.length() + 1][2001];
        for (int[][] matrix : dp) {
            for (int[] row : matrix) {
                Arrays.fill(row, -1);
            }
        }
        return dfs(0, 0, 0, s1, s2);
    }
}
