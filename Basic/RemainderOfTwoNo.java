package Basic;
import java.util.Scanner;
public class RemainderOfTwoNo {
    @SuppressWarnings("resource")
    public static void main(String[] args){
        Scanner x = new Scanner(System.in);

        System.out.print("Enter first number greater than second number ");
        int a = x.nextInt();

        System.out.print("Enter second number ");
        int b = x.nextInt();

        // int rem = a % b;
        int rem = a - b*(a/b);

        System.out.println("The remainder is " + rem);
    }
}
