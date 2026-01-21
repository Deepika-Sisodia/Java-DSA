
public class Binary_Search_tree{
    public class Node{
        int val;
        Node left;
        Node right;
    }

    private Node root;

    public Binary_Search_tree(int[] in){
        root = Create_Tree(in,0,in.length-1);
    }

    private Node Create_Tree(int[] in, int si, int ei){
        if(si>ei){
            return null;
        }

        int mid = (si+ei)/2;
        Node nn = new Node();
        nn.val = in[mid];
        nn.left = Create_Tree(in, si, mid-1);
        nn.right = Create_Tree(in, mid+1, ei);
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


}