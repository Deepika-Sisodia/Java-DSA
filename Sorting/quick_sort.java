public class quick_sort {
    public static void main(String[] args) {
        int[] arr = {7,6,5,4,3,2,1};

        quickSort(arr, 0, arr.length-1);

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }

    public static void quickSort(int[] arr, int si, int ei){
        if(si>=ei){
            return;
        }

        int idx = partition(arr,si,ei);
        quickSort(arr, si, idx-1);
        quickSort(arr, idx+1, ei);
    }

    public static int partition(int[] arr, int si, int ei){
        int item = arr[ei];
        int idx = si;

        for(int i=si; i<ei; i++){
            if(arr[i]<=item){
                int temp = arr[i];
                arr[i] = arr[idx];
                idx++;
            }
        }

        int temp = arr[ei];
        arr[ei] = arr[idx];
        arr[idx] = temp;

        return idx;
    }
}
