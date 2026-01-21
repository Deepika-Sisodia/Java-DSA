package BT;
import java.util.List;

public class BinaryTreeRightView {
    public class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(){

        }

        TreeNode(int val){
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right){
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    class Solution{

        int maxd = 0;
        public void rightSide(TreeNode root, int cl){
            if(root == null){
                return;
            }
            
            if(maxd < cl){
                System.out.print(root.val + " ");
                maxd = cl;
            }
            

            rightSide(root.right, cl+1);
            rightSide(root.left, cl+1);
        }
    }
}
