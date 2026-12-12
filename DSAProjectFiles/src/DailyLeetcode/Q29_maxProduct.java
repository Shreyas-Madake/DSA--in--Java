package DailyLeetcode;

public class Q29_maxProduct {
    //see examplsl its in ans always +ve so we can control over -v3
    public long maxProduct(int[] nums) {
        int maxEl = Integer.MIN_VALUE;
        int secondMaxEl = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);

            if (val > maxEl) {
                secondMaxEl = maxEl;
                maxEl = val;
            } else if (val > secondMaxEl) {
                secondMaxEl = val;
            }
        }

        long ans = (long) maxEl * secondMaxEl * 100000;
        return ans;
    }
}
