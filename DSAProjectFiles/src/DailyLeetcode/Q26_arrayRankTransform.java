package DailyLeetcode;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Q26_arrayRankTransform {
    // PQ but index also inserting
    // imp PQ q but we will include index also with the val in pq
    // as we need to know the index
    public int[] arrayRankTransform(int[] arr) {
        int n=arr.length;
        //(element,index)
        PriorityQueue<int[]> pq=new PriorityQueue<>(new Comparator<int[]>(){
            public int compare(int x[], int y[]){
                return x[0]-y[0];
            }
        });
        for(int i=0;i<n;i++){
            pq.offer(new int[]{arr[i],i});
        }
        int rank=0;
        int prev=Integer.MAX_VALUE;
        while(!pq.isEmpty()){
            int curr[] =pq.poll();
            if(prev!=curr[0]){
                prev=curr[0];
                rank++;
            }
            arr[curr[1]]=rank;
        }
        return arr;

    }
}
