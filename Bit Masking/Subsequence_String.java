public class Subsequence_String {
    public static void main(String[] args) {
        String s = "abc";
        // power set of s
        subsequence(s);
    }

    public static void subsequence(String s){
        int n = s.length();
        for(int i=0; i<(1<<n); i++){
            pattern(s,i);
        }
    }

    public static void pattern(String s, int i){
        int idx = 0;
        String ans = "";
        while(i>0){
            if((i&1)==1){
                ans = ans + s.charAt(idx);
            }
            i >>= 1;
            idx++;
        }

        System.out.println(ans);
    }
}
