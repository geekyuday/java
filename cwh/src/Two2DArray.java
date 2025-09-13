import java.util.Scanner;

public class Two2DArray {
    public static void main(String[] args) {
        int arr[][];
        arr  = new int[3][3];
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the element of 3 x 3 matrix");
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = scan.nextInt();
            }
        }
        // Printing 2D array
        System.out.println("Printing element of 3 x 3 matrix");
        for (int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
    }
}
