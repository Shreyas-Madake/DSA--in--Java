package DailyLeetcode;

import java.util.ArrayList;
import java.util.List;

public class Q31_maxKDivisibleComponents {
    static class Solution {
        // we will start from leaf as it is not dependent upon anyone
        // will go from leaf node to up
        // we will start from any node will make an adjencncy lisst
        // will do dfs as will start from any node and go to leaf then will go back up again

        //
        public int maxKDivisibleComponents(int n, int[][] edges, int[] values, int k) {
            // adjacency list from edges
            List<Integer>[] adjList = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                adjList[i] = new ArrayList<>();
            }
            for (int[] edge : edges) {
                int node1 = edge[0];
                int node2 = edge[1];
                adjList[node1].add(node2);
                adjList[node2].add(node1);
            }
            int[] componentCount = new int[1];
            dfs(0, -1, adjList, values, k, componentCount);
            return componentCount[0];
        }

        long dfs(int currentNode, int parentNode, List<Integer>[] adjList,
        int[] nodeValues, int k, int[] componentCount) {
            long sum = 0;
            for (int neighborNode : adjList[currentNode]) {
                if (neighborNode != parentNode) {
                    // check the sum
                    sum += dfs(neighborNode, currentNode, adjList, nodeValues, k, componentCount);
                }
            }
            sum += nodeValues[currentNode];
            if (sum % k == 0) {
                componentCount[0]++;
                sum = 0;
            }
            return sum;
        }
    }
}
