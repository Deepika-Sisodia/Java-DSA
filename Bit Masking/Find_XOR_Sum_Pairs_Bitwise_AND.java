public class Find_XOR_Sum_Pairs_Bitwise_AND {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3}, arr2 = {6,5};
        int xor1 = 0;
        int xor2 = 0;

        for(int i : arr1){
            xor1 ^= i;
        }
        for(int i: arr2){
            xor2 ^= i;
        }

        System.out.println(xor1&xor2);
    }
}
