package DailyLeetcode;

public class Q20_minimumBuckets {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ans++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ans++;
                    i++;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }

        return ans;
    }
}
