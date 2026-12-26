package DailyLeetcode;

import java.util.HashSet;
import java.util.Set;

public class Q50_lenLongestFibSubseq {
    // we can do like we will go to each 2 numbers and calculate the fibo
    // if the number is present in the array we will take it
    public int lenLongestFibSubseq(int[] arr) {
        int n=arr.length;
        Set<Integer> set=new HashSet<>();
        for(int num:arr){
            set.add(num);
        }
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int prev=arr[j];
                int curr=arr[i]+arr[j];// we gponna cal all fibo eg[1,2,3,4,5,6,7,8]
                // we aill try with 1,2 as first 2 then 1+2=3 will check if its in set or not if yes we ill take it then 1,2,3 then 3+2=5 again chek if its in set or not
                //1,2,3,5 now 5+3 and so on
                // then we will start with 1,3 as base length 2 then 1,4 then after j loop end then 2,3 and so on...
// we will update curr and prev on the go so we continue to get the fibo
                int len=2;// as min length will be 2 only we will increse the length as we go forward
                while(set.contains(curr)){
                    int temp=curr;
                    curr+=prev;
                    prev=temp;
                    max=Math.max(max,++len);// ++ len as we took 2 alredy as the staring len so we will just increce henceforth
                }
            }
        }
        return max;
    }
}
