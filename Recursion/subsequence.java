package Recursion;

import java.util.ArrayList;

public class subsequence {
    public static void main(String[] args) {
        String ques = "abc";
        ArrayList<String> ll = new ArrayList<>();
		print(ques, "",ll);
        System.out.println(ll);
	}

	public static void print(String ques, String ans,ArrayList<String> ll) {
		if (ques.length() == 0) {
			// System.out.println(ans);
            ll.add(ans);
			return;
		}
		char ch = ques.charAt(0);
		print(ques.substring(1), ans,ll);
		print(ques.substring(1), ans + ch,ll);

    }
}
