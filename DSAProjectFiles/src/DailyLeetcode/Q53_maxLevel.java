package DailyLeetcode;

public class Q53_maxLevel {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        while(x<100){
            // hai ocst sathi ahe
            int cost=(x<70)? fastRate:slowRate;
            if(t<cost) break;
            t=t-cost;
            x++;
        }
        return x;
    }
}
