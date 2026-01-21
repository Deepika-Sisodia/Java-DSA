public class Bitwise_XOR_all_pairings {
    public static void main(String[] args) {
        int[] nums1 = {2,1,3}, nums2 = {10,2,5,0};
        System.out.println(all_pairing(nums1, nums2));

    }
    public static int all_pairing(int[] nums1, int[] nums2){
        int n = nums1.length;
        int m = nums2.length;
        if(n%2==0 & m%2==0){
            return 0;
        }
        int xor1 = Bitwise_XOR(nums1);
        int xor2 = Bitwise_XOR(nums2);
        if(n%2==1 & m%2==1){
            return xor1^xor2;
        }
        else if(n%2==1){
            return xor2;
        }
        else{
            return xor1;
        }
    }

    public static int Bitwise_XOR(int[] arr){
        int xor = 0;
        for(int v: arr){
            xor ^= v;
        }

        return xor;
    }
}
