package DailyLeetcode;

import java.util.Arrays;

public class Q17_Palindrome_Partitioning_II {
    public boolean ispal(String s, int i, int j){
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public int solve(String s,int i,int j,int[][] dp){
        if(i>=j) return 0;

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(ispal(s,i,j)) return dp[i][j]=0;

// cuts for every index
        //aab a ab a b cut=2
        // aab aab
        //aa b ans cut=1

        int res=Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++){
            if(ispal(s,i,k)){
                int t=1+ solve(s,k+1,j,dp);
                res=Math.min(res,t);
            }
        }
        return dp[i][j]=res;

    }
    public int minCut(String s) {
        int n=s.length();
        int[][] dp =new int[n][n];
        for(int[] r:dp){
            Arrays.fill(r,-1);
        }
        return solve(s,0,n-1,dp);
    }
}
