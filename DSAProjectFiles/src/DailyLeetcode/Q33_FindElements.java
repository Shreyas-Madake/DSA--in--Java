package DailyLeetcode;

import java.util.HashSet;

public class Q33_FindElements {
    // ITS EASY WE can see we will use dfs
    // but as we kow dfs has 3 traversal, pre post and in
    // here we will use preorder as we iwll go to root first then left then right
    //(root,left,right) as in ts q we need to know about root rirst to solve for left and right chile

    // we can use a hashset as we also need to find the trget
    HashSet<Integer> set=new HashSet<>();

    public Q33_FindElements(TreeNode root) {
        dfs(root,0); // as in q we need to give root.val==0
    }

    public boolean find(int target) {
        if( set.contains(target)) return true;
        return false;

    }
    // this is our normal dfs fucntion
    public void dfs(TreeNode root, int val){
        if(root==null) return;// as usual bc
        root.val=val;
        set.add(val);
        dfs(root.left,2*val+1);// for left trversal
        dfs(root.right,2*val+2);// for right trversal
    }

}
