package DailyLeetcode;

public class Q54_minLights {
    // WATCH DIFFERENCE TECHNIQUE OF MIK
    // before starting we can just update the position receving lht the non zero value which ca provide light to its neighbour
    // its a range update problem
    // we can solve it useing DAT(Difference array technique) as in this tecnhinew also we have a range and we need to update in that range
    //DAT(Difference array technique) goes like this:
    // amke a array name diff(difference) size of the actual array given in q stating all valuse will be zero in the diff array
    // as  in lights array we need to pick the non zero array and tell in what range we can give lights to other bulbs so if we found a non zero element in the lights array we will cal its L and R :L is in left till what index it can update and R for the right L and R are given in the q only L=max(0, i - v), r=min(n - 1, i + v) so for eg: its 2 at index 3 range is(1,4)

    //so in diff array we will only +1 in the range (L,R) diff[L]+=1; chek right side if its out of bound or not if(R+1<n)diff[R+1]-=1
    //at end take cumulative sum of diff array
    //we will update the arry with 1 so we can say its visible

    // now we need to ? hpow to put bulb in remaining positions
    // vvi step  suppose after cumulativesum the array is like this: {0,0,0,1,1,1,0,0}
    // so in the index 0 we got 0 but we will add bulb to its index 1 as now we can provide light to index 0 and 2 also now so we are thinking it greedly
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n]; // Initialize the difference array

        // Apply range updates using the lights array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);

                diff[L] += 1;
                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }

        int cumSum = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            cumSum += diff[i];

            if (cumSum == 0) {
                result += 1;
                cumSum += 1;

                int R = Math.min(n - 1, i + 2);

                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }

        return result;
    }
}
