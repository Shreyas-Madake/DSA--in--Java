package DailyLeetcode;

import java.util.HashMap;

public class Q25_arrayChange {
    // a good hash map q
    // as teh distich word is highlited in the q we get some hint of hashmap
    // we will store key as nums and val as its nums inde
    // eg for nums value 1:0 its on index 0, 2:1,4:3,6:4
    //will make for in operations for(operation-->) eg [1,3] op 1
    // so now oldval=1, newval=3, idx=map(1); to find idx of oldval in hashmap
    //then update it arr[idx]=newvalue,then map.remove(oldvalue, map.put(newvalue,idx))
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] op: operations){
            int oldval=op[0];
            int newval=op[1];
            int index=map.get(oldval);
            nums[index]=newval;
            map.remove(oldval);
            map.put(newval,index);
        }
        return nums;
    }
}
