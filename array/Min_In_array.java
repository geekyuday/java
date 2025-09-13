package array;

public class Min_In_array {
    public static void main(String[] args) {
        int arr[] = {12,66,4,5,78,96,45,25,75,35,65,27};
        System.out.println("Size of array : "+arr.length);
        int min = Integer.MAX_VALUE;
        for(int x : arr){
            if(x<min) min = x;
        }
        System.out.println("Minimum element in array : "+min);
    }
}
