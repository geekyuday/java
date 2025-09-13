public class Maximun_Min_Recursive {

    static int minR(int arr[],int size){
        if(size==1) {
            return arr[0];
        }
        else{
                return Math.min(arr[size-1],minR(arr,size-1));
        }
    }

    static int maxR(int arr[],int size){
        if(size==1) {
            return arr[0];
        }
        else{
            return Math.max(arr[size-1],maxR(arr,size-1));
        }
    }

    public static void main(String[] args) {
        int arr[] ={45,-15,6,3,7,9,1003,53,63};
        int min = minR(arr,arr.length);
        int max = maxR(arr,arr.length);
        System.out.println("Maximum in Array is : " +max);
        System.out.println("Minimum in Array is : " + min);
    }
}
