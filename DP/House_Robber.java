import java.util.*;
public class House_Robber {
    public static void main(String[] args) {
        int[] arr = {7,5,3,13,1};
        int[] dp = new int[arr.length];
        Arrays.fill(dp,-1);
        // System.out.println(robber(arr, 0, dp));
        // System.out.println(robber(arr, arr.length-1, dp));
        System.out.println(robber(arr, dp));
    }

    // public static int robber(int[] arr, int i, int[] dp){
    //     if(i>=arr.length){
    //         return 0;
    //     }
    //     if(dp[i]!=-1){
    //         return dp[i];
    //     }
    //     int rob = arr[i] + robber(arr, i+2, dp);
    //     int not_rob = robber(arr, i+1, dp);
    //     return Math.max(rob, not_rob);
    // }

    // public static int robber(int[] arr, int i, int[] dp){
    //     if(i<0){
    //         return 0;
    //     }
    //     if(dp[i]!=-1){
    //         return dp[i];
    //     }
    //     int rob = arr[i] + robber(arr, i-2, dp);
    //     int not_rob = robber(arr, i-1, dp);
    //     return Math.max(rob, not_rob);
    // }

    public static int robber(int[] arr, int[] dp){
        if(arr.length==1){
            return arr[0];
        }
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0],arr[1]);
        for(int i=2; i<arr.length; i++){
            int rob = arr[i] + dp[i-2];
            int dont_rob = dp[i-1];
            dp[i] = Math.max(rob,dont_rob);
        }

        return dp[dp.length-1];
    }
}
