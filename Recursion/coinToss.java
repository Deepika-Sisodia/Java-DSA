package Recursion;

import java.util.ArrayList;

public class coinToss{
    public static void main(String[] args) {
        ArrayList<String> ll = new ArrayList<>();
        int n = 4;
        coinToss(n,"",ll);
        System.out.println(ll);
    }

    public static void coinToss(int n, String ans, ArrayList<String> ll) {
        if(n==0){
            // System.out.println(ans);
            ll.add(ans);
            return;
        }
        if(ans.length()==0 || ans.charAt(ans.length()-1)!='H'){
            coinToss(n-1, ans+"H",ll);
        }
        if(ans.length()==0 || ans.charAt(ans.length()-1)!='T'){
            coinToss(n-1, ans+"T",ll);
        }
        
    }
}