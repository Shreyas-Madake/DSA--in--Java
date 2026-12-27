package DailyLeetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Q52_findPermutationDifference {
    public long findPermutationDifference(String s, String t) {
        int n=s.length();
        long ans=0;

        // as string can contain duplicates so will store there position of both in a list
        Map<Character, List<Integer>> fors=new HashMap<>();
        Map<Character,List<Integer>> fort=new HashMap<>();
        for(int i=0;i<n;i++){
            char schar=s.charAt(i);
            char tchar=t.charAt(i);
            if(!fors.containsKey(schar)){
                fors.put(schar,new ArrayList<>());
            }
            fors.get(schar).add(i);
            if(!fort.containsKey(tchar)){
                fort.put(tchar,new ArrayList<>());
            }
            fort.get(tchar).add(i);
        }
        for(char c:fors.keySet()){
            List<Integer> list1=fors.get(c);
            List<Integer> list2=fort.get(c);
            for(int j=0;j<list1.size();j++){
                ans+=Math.abs(list1.get(j)-list2.get(j));
            }
        }
        return ans;
    }
}
