import java.util.*;
public class insertion_sort {
    public static void main(String[] args) {
        // int[] arr = {7,4,2,5,1,6};

        // for(int i=1; i<arr.length; i++){
        //     int key = arr[i];
        //     int j = i-1;
        //     while (j >= 0 && arr[j] > key) {
        //         arr[j + 1] = arr[j];  // safe: j+1 is within bounds
        //         j--;
        //     }
        //     arr[j + 1] = key; // final correct position for key
        // }

        // for(int i=0; i<arr.length; i++){
        //     System.out.println(arr[i]);
        // }

        int[][] matrix = {{1,5,9},{10,11,13},{12,13,15}};
        int k = 8;
        int n = matrix.length;
        int[] ans = new int[n*n];

        for(int i=0; i<matrix.length; i++){
            Arrays.sort(matrix[i]);
        }

        int m = 0;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix.length; j++){
                ans[m++] = matrix[i][j];
            }
        }

        System.out.println(ans[k-1]);
    }
}
