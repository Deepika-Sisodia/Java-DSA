import java.util.Stack;

import org.w3c.dom.Node;

public class Build_BT_Using_Infix {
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


    public class Solution{
        
    }

    public Node expTree(String s){
        String PostFix = getPostFix(s);
        Stack<Node> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(ch=="+" || ch=="-" || ch=="*" || ch=="/"){
                Node nn = new Node(ch);
                Node right = st.pop();
                Node left = st.pop();
                nn.right = right;
                nn.left = left;
                st.push(nn);
            }
            else{
                st.push(new Node(ch));
            }
        }

        return st.peek();
    }

    public String getPostFix(String s){
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch>='0' && ch<='9'){
                sb.append(ch);
            }
            else if(ch=='('){
                st.push(ch);
            }
            else if(ch==')'){
                while(st.peek()!='('){
                    sb.append(st.pop());
                }
                st.pop();
            }

            else{
                while(!st.isEmpty() && getValue(st.peek())>getValue(ch)){
                    sb.append(st.pop());
                }
                st.push(ch);
            }
        }

        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.toString();
    }

    public int getValue(char ch){
        if(ch=='*' || ch=='/'){
            return 2;
        }
        else if(ch=='-' || ch=='+'){
            return 1;
        }

        return -1;
    }


}
