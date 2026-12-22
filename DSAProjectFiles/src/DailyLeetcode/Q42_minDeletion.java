package DailyLeetcode;

import java.util.Arrays;

public class Q42_minDeletion {
    public int minDeletion(String s, int k) {
        int[] freq= new int[26];
        // Count frequency of each character
        for(char ch: s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int sum=0;
        for(int i=0;i<26-k;i++){
            sum+=freq[i];
        }
        return sum;

    }
}
