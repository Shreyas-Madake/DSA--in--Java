package DailyLeetcode;

import java.util.ArrayList;
import java.util.List;

public class Q46_wordSubsets {
    // vvi staring q for character count
    // we have to store the max requiremnt of character in the map
    // but see in constrains its lower case english letters therefore we dont need hashmap we can make array of 26 charcater
    public List<String> wordSubsets(String[] words1, String[] words2) {
        List<String> res=new ArrayList<>();
        int[] freq1=new int[26];
        for(String word:words2){
            int[] temp2=new int[26];
            for(char ch:word.toCharArray()){
                temp2[ch-'a']++;
                freq1[ch-'a']=Math.max(freq1[ch-'a'],temp2[ch-'a']);
            }
        }
        for(String word:words1){
            int[] freq2=new int[26];
            for(char ch:word.toCharArray()){
                freq2[ch-'a']++;

            }
            if(issubset(freq1,freq2)){
                res.add(word);
            }
        }
        return res;
    }
    private boolean issubset(int[] freq1, int[] freq2){
        for(int i=0;i<26;i++){
            if(freq2[i]<freq1[i]){
                return false;
            }

        }
        return true;
    }
}
