public class Neighboring_Bitwise_XOR {
    public static void main(String[] args) {
        int[] derived = {1,1,0};
        System.out.println(doesValidArrayExist(derived));
    }

    public static boolean doesValidArrayExist(int[] arr){
        int xor = 0;
        for(int v: arr){
            xor ^= v;
        }

        return xor==0;
    }
}
