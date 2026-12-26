package DailyLeetcode;

import java.util.*;

public class Q49_toggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int n:bulbs){
            map.put(n,map.getOrDefault(n,0)+1);

        }
        // for-each loop used to traverse  every keyvalue pair in the hashmap
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()%2!=0){
                res.add(entry.getKey());

            }
        }
        Collections.sort(res);
        return res;
    }
}
