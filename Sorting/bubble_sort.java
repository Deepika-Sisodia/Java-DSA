public class bubble_sort{
    public static void main(String[] args){
        int[] arr = {7,4,2,5,1,6};
        for(int i=0; i<arr.length-1; i++){
            boolean swap=false;
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = true;
                }
            }
            if(swap==false){
                break;
            }
        }

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}