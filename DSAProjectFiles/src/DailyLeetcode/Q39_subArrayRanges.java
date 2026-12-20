package DailyLeetcode;

public class Q39_subArrayRanges {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int max=nums[i];
            int min=nums[i];
            // this loop is for to generate all subarray separetly
            // eg [1],[2],[3],[1,2],[2,3],[1,2,3]

            for(int j=i;j<n;j++){
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                sum+=(max-min);
            }
        }
        return sum;
    }
}
