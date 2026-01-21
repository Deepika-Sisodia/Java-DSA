package constant_window;
public class maxsum_subarray_sizek{
    public static void main(String[] args) {
        int[] arr = {-1,2,3,3,4,5,-1};
        int k = 3;
        int maxSum = 0;
        int sum = 0;

        for(int i=0; i<k; i++){
            sum+=arr[i];
        }

        int l = 0;
        int r = k-1;

        while(r<arr.length-1){
            sum = sum - arr[l]; // shrink
            l++;
            r++;
            sum = sum + arr[r]; // expand
            maxSum = Math.max(maxSum,sum);

        }

        System.out.println(maxSum);
    }
}
