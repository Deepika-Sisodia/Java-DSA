public class Single_NumberIII {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,2,5};
        int[] ans = singleNum(arr);
        for(int i=0; i<ans.length; i++){
            System.out.print(ans[i]+" ");
        }
    }

    public static int[] singleNum(int[] arr){
        int xor = 0;
        for(int i=0; i<arr.length; i++){
            xor = xor^arr[i];
        }

        int mask = (xor & (-1*xor));
        int a = 0;
        for(int i=0; i<arr.length; i++){
            if((mask & arr[i]) != 0){
                a = a^arr[i];
            }
        }

        int b = xor^a;
        
        return new int[] {a,b};
    }
}
