package DailyLeetcode;

import java.util.ArrayList;
import java.util.List;

public class Q34_findFarmland {
    //vvvi observation here the bottom right cell/
    //among all the land cells combines is haing the largest row no and col no
    // among the connected land
    int m;
    int n;
    List<int[]> res=new ArrayList<>();
    int[][] directions={{0,1},{0,-1},{1,0},{-1,0}};
    void dfs(int[][] land,int i,int j, int[] bottomright){
        land[i][j]=0;// to mark it as visited
        // as the bottom orht is where row and col of that component is mac

        bottomright[0]=Math.max(bottomright[0],i);
        bottomright[1]=Math.max(bottomright[1],j);

        for(int[] dir:directions){
            int newi= i+ dir[0];
            int newj= j+ dir[1];
            if(newi>=0 && newi<m && newj>=0 && newj<n && land[newi][newj]==1){
                dfs(land,newi,newj,bottomright);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        m=land.length;
        n=land[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int r1=i;// as sating index top left corner
                    int c1=j;
                    int[] bottomright={-1,-1};// bottom right r2,c2 we initialise it -1 initially
                    dfs(land,i,j,bottomright);
                    res.add(new int[]{r1,c1,bottomright[0],bottomright[1]});
                }
            }
        }
        return res.toArray(new int[0][]);
    }
}
