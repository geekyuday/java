package array;

public class Sum_of_array {
    public static void main(String[] args) {
        int arr[] = {12,66,4,5,78,96,45,25,75,35,65,27};
        int sum = 0;
        for(int x : arr){
            sum += x;
        }
        System.out.println("sum of element in array : "+sum);

    }
}
