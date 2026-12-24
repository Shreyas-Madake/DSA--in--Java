package DailyLeetcode;

import java.util.Arrays;

public class Q44_appealSum {
    // vvvi string q here we need to make a math formula
    // istead of calululating all string we will chek the that the distint character occured in how many substrings
    //
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            ans += (long)(i - last[ch]) * (n - i);// formula

            last[ch] = i;
        }

        return ans;
    }
}
