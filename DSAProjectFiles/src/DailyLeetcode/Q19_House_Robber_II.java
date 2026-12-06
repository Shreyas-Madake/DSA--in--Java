package DailyLeetcode;

import java.util.Arrays;

public class Q19_House_Robber_II {
    // vvimp q of 1D-DP
    private int solve(int[] nums, int i, int end, int[] dp) {
        if (i > end) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int take = nums[i] + solve(nums, i + 2, end, dp);
        int skip = solve(nums, i + 1, end, dp);

        return dp[i] = Math.max(take, skip);
    }
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        if (n == 2) {
            return Math.max(nums[0], nums[1]);
        }

        int[] dp = new int[n];

        // Case 1 - Take first house (0th index), so we cannot rob the last house (stop at n-2)
        Arrays.fill(dp, -1);
        int take0thIndexHouse = solve(nums, 0, n - 2, dp);

        // Case 2 - Skip first house (start at 1st index), so we can rob up to the last house (n-1)
        Arrays.fill(dp, -1);
        int take1stIndexHouse = solve(nums, 1, n - 1, dp);

        return Math.max(take0thIndexHouse, take1stIndexHouse);
    }
}
