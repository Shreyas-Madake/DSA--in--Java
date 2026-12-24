package DailyLeetcode;

public class Q47_minimumLength {
    // see constraints lower case eng letter then cal frequncy
    // the charter which is occureing even times will be reduce to 2
    // eg b b b b b see after deting the closet occurance its left with b b
    // and which are ocuuring odd times reduce to 1
    // so eg:abaacbcbb here a:3, b:4, c:2 -> here a is odd so reduce to 1
    // b and c are evn so reduce to 2 1+2+2 = length =5 that is our ans
    public int minimumLength(String s) {
        int n=s.length();
        int count=0;
        int[] freq=new int[26];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                if(freq[i]%2==0){
                    count+=2;
                }
                else{
                    count++;
                }
            }
        }
        return count;
    }
}
