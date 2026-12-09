package DailyLeetcode;

import java.util.LinkedList;
import java.util.Queue;

public class Q24_isEvenOddTree {
    //bfs as level order traversal
    public boolean isEvenOddTree(TreeNode root) {
        boolean iseven=true; // true as first level is 0 which is even
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int len=queue.size();
            int prev=(iseven)?Integer.MIN_VALUE: Integer.MAX_VALUE;
            for(int i=0;i<len;i++){
                TreeNode node=queue.poll();
                // when even: Value--> odd and st inc
                // when odd: Value--> even and st dsc
                int curr=node.val;

                if((iseven && (curr%2==0|| curr<=prev)) || (!iseven && (curr%2!=0|| curr>=prev))){
                    return false;
                }
                prev=curr; // updateing prev as weed this for each level
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
            }
            iseven=!iseven;// vvi as after leach level index of level changes
            // and after finishing for loop we enter next level as for loop goes till thats levels size only
        }
        return true;
    }
}
