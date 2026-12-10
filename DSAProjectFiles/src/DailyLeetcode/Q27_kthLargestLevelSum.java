package DailyLeetcode;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Q27_kthLargestLevelSum {
    // BFS imp and the pq easy q just do bfs revision
    public long kthLargestLevelSum(TreeNode root, int k) {
        Queue<TreeNode> queue=new LinkedList<>();
        PriorityQueue<Long> pq =new PriorityQueue<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            long sum=0;
            for(int i=0;i<size;i++){
                TreeNode node=queue.poll();
                sum+=node.val;
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
            pq.offer(sum);
            if(pq.size()>k){
                pq.poll();
            }
        }
        if(pq.size()<k) return -1;
        return pq.peek();
    }
}
