package DailyLeetcode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Q30_reverseOddLevels {
    // see to swap the same level val and not changing the child node
    // we can use list to store and then swap through list vvi thought process
    public TreeNode reverseOddLevels(TreeNode root) {


        Queue<TreeNode> queue=new LinkedList<>();
        queue.offer(root);
        int level=0;
        while(!queue.isEmpty()){
            int size=queue.size();
            ArrayList<TreeNode> list=new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode node=queue.poll();
                if(node.left!=null){
                    queue.offer(node.left);
                }
                if(node.right!=null){
                    queue.offer(node.right);
                }
                if(level%2!=0){
                    list.add(node);
                }
            }
            // after for loop as we know the level is over new level start
            // so we will swap 2 pointer swapping
            if(level%2!=0){
                int r=0;
                int l=list.size()-1;
                while(r<l){
                    int temp=list.get(r).val;
                    list.get(r).val=list.get(l).val;
                    list.get(l).val=temp;
                    r++;
                    l--;
                }

            }
            level++;// after for loop level changes
        }
        return root;
    }
}
