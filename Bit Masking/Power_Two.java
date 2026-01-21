public class Power_Two {
    public static void main(String[] args) {
        int n = 64;

        if(n<=0){
            System.out.println("false");
            return;
        }

        int p = Math.abs(n);
        int ans = p&(p-1);

        if(ans==0){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}
