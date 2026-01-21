package Recursion;

import java.util.ArrayList;

public class permutations_string {
    public static void main(String[] args) {
        String s = "abc";

        ArrayList<String> ll = new ArrayList<>();
    
        print(s,"",ll);

        System.out.println(ll);
    }

    public static void print(String s, String ans, ArrayList<String> ll) {
        if(s.length()==0){
            ll.add(ans);
            return;
        }

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            String s1 = s.substring(0, i);
            String s2 = s.substring(i+1);
            print(s1+s2, ans+ch, ll);
        }
    }
}
