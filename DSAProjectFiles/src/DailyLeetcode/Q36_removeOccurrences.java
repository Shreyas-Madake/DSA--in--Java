package DailyLeetcode;

public class Q36_removeOccurrences {
    // vvi string recur
    // manually scan s checking every substring of length part.length(), and as soon as you find one that matches part, skip it, concatenate the rest, and recurse.
    public String removeOccurrences(String s, String part) {
        int n=s.length();
        int m=part.length();
        for(int i=0;i<=n-m;i++){
            if(s.substring(i,i+m).equals(part)){
                String rem=s.substring(0,i)+ s.substring(i+m);
                return removeOccurrences(rem,part);
            }
        }
        return s;
    }
}
