package DailyLeetcode;

import java.util.Arrays;

public class Q18_Last_Stone_Weight_II {
    //  imp here greedy cant work as if our dumb ass brain think ki jar apan pick 2 lagrest and smash them and add it we will get ans as we want to mke it min
    //it will work on exampl1 but not on example 2
    // its a classic 0-1 knapsack
    // this question is all about math;
    // but we will use greddy
    public int lastStoneWeightII(int[] stones) {
        int stoneSum = 0;
        for (int stone : stones) {
            stoneSum += stone;
        }
        // we want to go till total stone sum middle
        int target = (stoneSum + 1) / 2; // Equivalent to ceil(stoneSum / 2.0)

        int[][] dp = new int[stones.length][target + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return dfs(0, 0, target, stoneSum, stones, dp);
    }

    private int dfs(int i, int total, int target, int stoneSum, int[] stones, int[][] dp) {
        if (total >= target || i == stones.length) {
            return Math.abs(total - (stoneSum - total));
        }

        if (dp[i][total] != -1) {
            return dp[i][total];
        }

        int skip = dfs(i + 1, total, target, stoneSum, stones, dp);
        int take = dfs(i + 1, total + stones[i], target, stoneSum, stones, dp);

        return dp[i][total] = Math.min(skip, take);
    }
}
