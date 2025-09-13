import java.util.Scanner;

public class PatternPrinting {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // 1 pattern  Printing
//        int n = 4;
//        for (int i=0;i<=n;i++){
//            for(int j=i;j<n;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }


         // 2. Sum of first even number using while loop
//        int x= 1;
//        int sum = 0;
//        while ( x<10){
//            if(x%2==0){
//                sum += x;
//            }
//            x++;
//        }
//        System.out.println("Sum is : "+sum);


//   3. Table Printing
//        System.out.print("Enter the number : ");
//        int n = scan.nextInt();
//        for(int i=1;i<11;i++){
//            System.out.printf("%d X %d = %d\n",n,i, n*i);
//        }


//  4. Factorial of n
        System.out.print("Enter the number for factorial : ");
        int p = scan.nextInt();
        for(int i=p-1;i>1;i--){
            p *= i;
        }
        System.out.println("Factorial is " + p);
    }
}
