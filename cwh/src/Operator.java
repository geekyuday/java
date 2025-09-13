import java.util.Scanner;

public class Operator {
    public static void main(string[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();

        // Arithmetic Operator
        System.out.println("Sum "+ (a+b));
        System.out.println("Difference "+ (a-b));
        System.out.println("Quotient "+ (a/b));
        System.out.println("Product "+ (a*b));
        System.out.println("Remainder "+ (a%b));
        //4.8%1.1 = Return Decimal Remainder


        //Comparison Operator

        // Logical Operator
        System.out.println(a>2 && b>0);
        System.out.println(a>0 || b>2);

        // Bitwise Operator
        System.out.println("Bitwise and "+(2&3));

        /*

        Precedence is same as you see in c++
        * , /  => same Precedence  ,Associativity left to right
        %
        +,-  => same Precedence  ,Associativity left to right

         */

    }
}
