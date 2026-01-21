package variable_size;

public class longest_subarray_sum_greaterthanequal_k {
    public static void main(String[] args) {
        int[] arr = {2,5,1,10,10};
        int k = 14;
        int l = 0 , r = 0 , sum = 0 , maxLen = 0;
        while(r<arr.length){
            sum = sum+arr[r];

            while (sum>k) {
                sum-=arr[l];
                l++;
            }

            if(sum<=k){
                maxLen = Math.max(maxLen,r-l+1);
            }
            
            r++;
        }
        System.out.println(maxLen);
    }
    
}
