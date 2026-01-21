package Recursion;
import java.util.*;

public class occurence {
    public static void main(String[] args) {
        int[] arr = {2,3,4,6,4,3,7};
        int item = 4;

        ArrayList<Integer> ll = new ArrayList<>();
        index(arr,item,0,ll);
        System.out.println(ll);
    }

    public static void index(int[] arr, int item, int i, ArrayList<Integer> ll){
        if(i==arr.length){
            return;
        }

        if(arr[i]==item){
            ll.add(i);
        }

        index(arr, item, i+1, ll);
    }
}
