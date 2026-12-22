package DailyLeetcode;

import java.util.ArrayList;

public class Q43_insert {
    // here we cant use array as we dont know the size of output
    // vvvi arraylist concept
    // therefore we will use arraylist like eg: res<[],[]> as there is no size of list we can append as much as we want so after we know how many elemnt in arraylist so we will use its size to make a 2d array and return it
    // we know right to merge interval like [3,5], [4,7]
    // here we will take min of both sarting that is min of 3,4 and max of endings so our final interval will be [3,7];
    // case 1:we will directly add those interval which dont need to get invole in merge that is before merging if(intervals[i][1]<newI[0]) if intervals engling is smaller that new interval start we directly put it in mres and merging has not started yet
    // case 2:then merge case like if(newI[1]>=intervals[i][0]) if newintervals ending is grater than starting intervals start here we will apply merging as we handle case 1 so before merging intervals will be in the res
    // case 3: where remaing will be directly appended in the res
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        ArrayList<int[]> res=new ArrayList<>();
        int i=0;
        while(i<n && intervals[i][1]<newInterval[0]){
            res.add(intervals[i]);
            i++;
        }
        // merging overlapping intervals if any
        while(i<n && newInterval[1]>=intervals[i][0]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;

        }
        res.add(newInterval);// outside loop as we need to find all pssible and then merge
        // append the remaing
        while(i<n){
            res.add(intervals[i]);
            i++;
        }
        return res.toArray(new int[res.size()][]);// this fucntion convers a list to array

    }
}
