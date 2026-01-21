public class Coin_change {
    public static void main(String[] args) {
        int[] arr = {1,2,5};
        int amount = 5;

        coin(arr,amount,0);

    }

    public static int coin(int[] arr, int amount, int idx){
        if(amount == 0){
            return 1;
        }
        if(idx == arr.length){
            return 0;
        }

        int inc = 0, exc = 0;
        if(arr[idx]<=amount){
            inc = coin(arr, amount-arr[idx], idx);
        }
        exc = coin(arr, amount, idx+1);
        return inc + exc;
    }
}
