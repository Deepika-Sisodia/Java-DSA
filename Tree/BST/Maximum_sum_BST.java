public class Maximum_sum_BST {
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

    public BstPair maxBST(TreeNode root){
        if(root == null){
            return new BstPair();
        }
        BstPair lbp = maxBST(root.left);
        BstPair rbp = maxBST(root.right);
        BstPair sbp = new BstPair();
        sbp.min = Math.min(lbp.min, Math.min(rbp.min, root.val)); 
        sbp.max = Math.max(lbp.max, Math.max(rbp.max, root.val)); 
        sbp.isbst = lbp.isbst && rbp.isbst && lbp.max < root.val && rbp.min > root.val;
        if(sbp.isbst){
            sbp.ans = Math.max(lbp.ans, Math.max(rbp.ans, sbp.sum));
        }
        else{
            sbp.ans = Math.max(lbp.ans, rbp.ans);
        }
        return sbp;
        
    }

    static class BstPair{
        boolean isbst = true;
        long max = Long.MIN_VALUE;
        long min = Long.MAX_VALUE;
        int sum = 0;
        int ans = 0; // only bst part sum
    }


}
