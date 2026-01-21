import java.util.*;
public class Minimum_Falling_Path {
    public static void main(String[] args) {
        int[][] matrix =  {{2,1,3},{6,5,4},{7,8,9}};
        int ans = Integer.MAX_VALUE;
        int[][] dp = new int[matrix.length][matrix[0].length];
        for(int[] a : dp){
            Arrays.fill(a, -66666);
        }
        for(int col = 0; col<matrix[0].length; col++){
            ans = Math.min(ans, min_path(matrix, 0, col, dp));
        }

        System.out.println(ans);
    }

    public static int min_path(int[][] matrix, int cr, int cc, int[][] dp){
        if(cc<0 || cc>=matrix[0].length){
            return Integer.MAX_VALUE;
        }
        if(cr == matrix.length-1){
            return matrix[cr][cc];
        }

        if(dp[cr][cc] != -66666){
            return dp[cr][cc];
        }

        int ld = min_path(matrix, cr+1, cc-1,dp);
        int rd = min_path(matrix, cr+1, cc+1,dp);
        int d = min_path(matrix, cr+1, cc,dp);
        return dp[cr][cc] = Math.min(rd, Math.min(ld,rd)) + matrix[cr][cc];
    }
}
