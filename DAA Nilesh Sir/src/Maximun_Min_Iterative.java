public class Maximun_Min_Iterative {
    public static void main(String[] args) {
        int arr[] ={45,829,-2,6,3,7,9,12,53,63};
        int n = arr.length;

        int max = arr[0];
        int min = arr[0];

        for(int i=0;i<n;i++){
            if(max < arr[i]){
                max = arr[i];
            }
            if(min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println("Maximum in Array is : " +max);
        System.out.println("Minimum in Array is : " + min);
    }
}
