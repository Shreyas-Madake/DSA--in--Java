package DailyLeetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Q28_replaceValueInTree {


    // vvi BFS tree question
    public TreeNode replaceValueInTree(TreeNode root) {
        // fast pass bfs
        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        ArrayList<Integer> levelsum=new ArrayList<>();
        // pass 1
        while(!queue.isEmpty()){
            int size=queue.size();
            int sum=0;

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
            levelsum.add(sum);
        }

        //pass 2
        int level=0;
        queue.offer(root);
        root.val=0;
        while(!queue.isEmpty()){
            int size=queue.size();


            for(int i=0;i<size;i++){
                int sum=0;// sum in forloop as now we nned sum of left and right child (siblings)
                TreeNode node=queue.poll();

                // sum+=node.val;
                // only sum of that node its left child sum +right child val
                // aswe are going level wise it will only check level wise node
                if(node.left!=null){
                    sum+=node.left.val;
                }
                if(node.right!=null){
                    sum+=node.right.val;
                }
                if(node.left!=null){
                    node.left.val=levelsum.get(level+1)-sum;// level +1 as we are on parent note in this pass 2 so we need total sum of next level
                    // to do
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    node.right.val=levelsum.get(level+1)-sum;
                    queue.offer(node.right);
                }
            }
            level++;// after for loop we go to lext level

        }
        return root;
    }
}
