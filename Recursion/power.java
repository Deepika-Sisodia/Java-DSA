package Recursion;

public class power {
    public static void main(String[] args) {
        int n = 3;
        int a = 3;
        System.out.println(pow(a, n));
    }

    public static int pow(int a, int n) {
        if(n==0){
            return 1;
        }

        return pow(a, n-1)*a;
    }
}
