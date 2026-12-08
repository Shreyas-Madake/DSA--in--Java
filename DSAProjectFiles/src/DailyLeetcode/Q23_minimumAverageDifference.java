package DailyLeetcode;

public class Q23_minimumAverageDifference {
    // imp as
    // eg 2 5 3 9 5 3 if at index 3 (i.e=9)
    //  LeftSum= 2+5+3 n1=(i+1) n1 is total number of elemnt on left
    //right sum  9+5+3 n2= n-(n1)
    //total sum=27 so we can only fint left sum while traversal and right sum = total sum -left sum left sum is cumulative sum
    // cumalative sum means sum till index i
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        long ls=0;
        long rs=0;
        int res=Integer.MAX_VALUE;
        int idx=-1;

        for(int i=0;i<n;i++){
            ls+=nums[i];
            rs=sum-ls;
            int n1=i+1;
            int n2=n-n1;
            long leftavg=ls/n1;
            long rightavg= (i== n-1) ? 0:rs/n2;
            int diff=(int)Math.abs(leftavg-rightavg);
            if(res>diff){
                res=diff;
                idx=i;
            }
        }
        return idx;
    }
}
