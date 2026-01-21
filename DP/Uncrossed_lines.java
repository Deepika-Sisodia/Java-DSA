public class Uncrossed_lines {
    public static void main(String[] args) {
        int[] arr1 = {1,2,4};
        int[] arr2 = {1,4,2};
        System.out.println(uncrossed(arr1, arr2));
    }

    public static int uncrossed(int[] arr1, int[] arr2){
        int[][] dp = new int[arr1.length+1][arr2.length+1];
        for(int i=1; i<dp.length; i++){
            for(int j=1; j<dp[0].length; j++){
                if(arr1[i-1] == arr2[j-1]){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else{
                    int f = dp[i-1][j];
                    int s = dp[i][j-1];
                    dp[i][j] = Math.max(f,s);
                }
            }
        }
        return dp[dp.length-1][dp[0].length-1];
            
    }
}
