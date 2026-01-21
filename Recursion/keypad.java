package Recursion;

import java.util.ArrayList;

public class keypad {
    static String[] key = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

    public static void main(String[] args) {
        String s = "234";

        ArrayList<String> ll = new ArrayList<>();

        print(s,"",ll);

        System.out.println(ll);
    }

    public static void print(String s, String ans, ArrayList ll) {
        if(s.length()==0){
            ll.add(ans);
            return;
        }

        char ch = s.charAt(0);
        String getString = key[ch-'0'];
        for(int i=0; i<getString.length(); i++){
            print(s.substring(1), ans+getString.charAt(i), ll);
        }
    }
}
