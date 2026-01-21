public class merge_sort {
    public static void main(String[] args) {
        int[] arr = {7,6,5,4,3,2,1};

        int[] ans = mergeSort(arr, 0, arr.length-1);

        for(int i=0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }

    public static int[] mergeSort(int[] arr, int si, int ei){
        if(si==ei){
            int[] bs = new int[1];
            bs[0]=arr[si];
            return bs;
        }

        int mid = (si+ei)/2;
        int[] left =  mergeSort(arr,si,mid);
        int[] right = mergeSort(arr,mid+1,ei);
        return merge(left,right);

    }

    public static int[] merge(int[] arr1, int[] arr2){
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] ans = new int[n1+n2];
        int i=0;
        int j=0;
        int k=0;
        while(i<n1 && j<n2){
            if(arr1[i]>arr2[j]){
                ans[k]=arr2[j];
                j++;
                k++;
            }
            else{
                ans[k]=arr1[i];
                i++;
                k++;
            }
        }

        while(i<n1){
            ans[k] = arr1[i];
            i++;
            k++;
        }
        while(j<n2){
            ans[k] = arr2[j];
            j++;
            k++;
        }

        return ans;
    }
}
