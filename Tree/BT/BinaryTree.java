package BT;
import java.util.*;

import javax.swing.tree.TreeNode;

public class BinaryTree {
    class Node{
        int val;
        Node left;
        Node right;

    }

    private Node root;
    Scanner sc = new Scanner(System.in);
    public BinaryTree(){
        root = CreateTree();
    }

    private Node CreateTree(){
        int item = sc.nextInt();
        Node nn = new Node();
        nn.val = item;
        boolean hlc = sc.nextBoolean();
        if(hlc){
            nn.left = CreateTree();
        }

        boolean hrc = sc.nextBoolean();
        if(hrc){
            nn.right = CreateTree();
        }

        return nn;
    }

    public void Display(){
        Display(root);
    }

    private void Display(Node nn){
        if(nn == null){
            return;
        }
        String s = "";
        s = "<--" + nn.val + "-->";
        if(nn.left!=null){
            s = nn.left.val + s;
        }
        else{
            s = "."+s;
        }

        if(nn.right!=null){
            s = s + nn.right.val;
        }
        else{
            s = s + ".";
        }

        System.out.println(s);
        Display(nn.left);
        Display(nn.right);
    }

    public int max(){
        return max(root);
    }

    private int max(Node node){
        if(node == null){
            return Integer.MIN_VALUE;
        }
        int lmax = max(node.left);
        int rmax = max(node.right);

        return Math.max(node.val, Math.max(lmax, rmax));
    }

    public boolean find(int item){
        return find(this.root, item);
    }
    private boolean find(Node nn, int item){
        if(nn == null){
            return false;
        }

        if(nn.val == item){
            return true;
        }
        boolean left = find(nn.left, item);
        boolean right = find(nn.right, item);
        return left || right;
    }
    
    public int ht(){
        return ht(this.root);
    }

    private int ht(Node node){
        if(node == null){
            return -1;
        }

        int lh = ht(node.left);
        int rh = ht(node.right);

        return Math.max(lh,rh)+1;
    }

    public void PreOrder(){
        PreOrder(root);
    }

    private void PreOrder(Node nn){
        if(nn == null){
            return;
        }
        System.out.print(nn.val+" ");
        PreOrder(nn.left);
        PreOrder(nn.right);
    }

    public void InOrder(){
        InOrder(root);
    }

    private void InOrder(Node nn){
        if(nn == null){
            return;
        }
        InOrder(nn.left);
        System.out.print(nn.val+" ");
        InOrder(nn.right);
    }

    public void PostOrder(){
        PostOrder(root);
    }

    private void PostOrder(Node nn){
        if(nn == null){
            return;
        }
        PostOrder(nn.left);
        PostOrder(nn.right);
        System.out.print(nn.val+" ");
    }


    public void LevelOrder(){
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            Node rv = q.remove();
            System.out.print(rv.val+" ");

            if(rv.left !=null){
                q.add(rv.left);
            }

            if(rv.right != null){
                q.add(rv.right);
            }
        }

        System.out.println();
    }


    // class Solution {
    // public List<List<Integer>> levelOrder(TreeNode root) {
    //     List<List<Integer>> ans = new ArrayList<>();
    //     traversal(root,0,ans);
    //     return ans;
    // }

    // private void traversal(TreeNode nn, int level, List<List<Integer>> ans){
    //     if(nn == null){
    //         return;
    //     }

    //     if(level == ans.size()){
    //         ans.add(new ArrayList<>());
    //     }

    //     ans.get(level).add(nn.val);

    //     traversal(nn.left,level+1,ans);
    //     traversal(nn.right,level+1,ans);
    // }


}
