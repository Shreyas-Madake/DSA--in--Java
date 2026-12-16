package DailyLeetcode;

public class Q35_longestSubarray {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prevLen = 0;
        int result = 1;

        int i = 0;

        while (i < n) {
            int j = i;

            // Find the current non-decreasing subarray
            while (j + 1 < n && nums[j] <= nums[j + 1]) {
                j++;
            }

            int currLen = j - i + 1;

            // Case 1: Extend the current subarray by changing one element
            int extendedLen = Math.min(currLen + 1, n);
            result = Math.max(result, extendedLen);

            // Case 2: Check whether previous and current subarrays can merge
            if (i >= 2) {

                // Check if we can merge by changing the element on the left
                boolean canMergeFromLeft = nums[i - 2] <= nums[i];

                // Check if we can merge by changing the element on the right
                boolean canMergeFromRight = false;

                if (i + 1 < n) {
                    canMergeFromRight = nums[i - 1] <= nums[i + 1];
                }

                // Merge both subarrays if either condition is satisfied
                if (canMergeFromLeft || canMergeFromRight) {
                    int mergedLen = prevLen + currLen;
                    result = Math.max(result, mergedLen);
                }
            }

            // Store the current subarray length for the next iteration
            prevLen = currLen;

            // Move to the next subarray
            i = j + 1;
        }

        return result;
    }
}
