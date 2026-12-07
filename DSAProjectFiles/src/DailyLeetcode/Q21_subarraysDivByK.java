package DailyLeetcode;
// vvi concept:
// a b c d e f g
// if sum of a+b+c+d+e  = s1
// and sum of a +b+c = s2
// when we divide s1 with k we get remainder x
// also if when we divide s2 with k if we get remainder as x
// then d+e(s2-s1) also divisible by k its remainder will be also x its 100% divisible by k
// we use HashMap to know that yeah we alredy encounted  x named remainder earlier so Map to store remainder
// see sash code for  k -sum subarray pattern or ts q

import java.util.HashMap;
import java.util.Map;

// all test cases will not run we need to handel -ve integers
// we need to convert all negative integres to positive
//(-R+k) negative remainder add k to it
// to convert -ve ramainder to positive=  (-R%k)+k;
public class Q21_subarraysDivByK {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1); // always as it is default
        int sum=0;
        int res=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int mod=sum%k;
            //convert negative remainder to positive
            if(mod<0){
                mod=mod%k +k;
            }
            if(map.containsKey(mod)){
                res+=map.get(mod);
            }
            map.put(mod,map.getOrDefault(mod,0)+1);// increse frequecy if present already else defauld will be 1

        }
        return res;

    }
}
