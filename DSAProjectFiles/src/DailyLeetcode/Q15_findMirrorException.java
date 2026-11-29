package DailyLeetcode;

import java.util.HashSet;
import java.util.Set;

public class Q15_findMirrorException {
    public int findMirrorException(int[] nums) {

        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int n:nums){
            int reev=rev(n);
            if(!set.contains(reev)){
                return n;
            }
        }
        return -1;

    }
    public int rev(int n){
        int r=0;
        while(n>0){
            r=r*10 + (n%10);
            n=n/10;
        }
        return r;
    }
}
