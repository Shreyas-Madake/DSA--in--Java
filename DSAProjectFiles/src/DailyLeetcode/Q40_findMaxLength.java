package DailyLeetcode;

import java.util.HashMap;

public class Q40_findMaxLength {
    // imp like question:find max length subarray of sum k
    //like if we got  x+k and we check that the sum x already there in hashmap or not
    // if present then index between them is our ans(x+k and x);
    // here we used to make hash map
    // hwere we used to store sum and its index
    // if we foud that sum again in the map we took that sum ndex where it found and cal the length
    // to fix k: here to see if sum is equal when we encounter 0 we will -1 and when 1 we will +1
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int maxLen = 0;
        int sum=0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            sum = sum + ((nums[i]==0)?-1:1);
            if(map.containsKey(sum)){
                int len = i - map.get(sum);
                maxLen = Math.max(maxLen,len);
            }else{
                map.put(sum,i);
            }
        }
        return maxLen;
    }
}
