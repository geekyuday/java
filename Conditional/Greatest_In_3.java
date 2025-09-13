package Conditional;

import java.util.Scanner;

public class Greatest_In_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter Second number : ");
        int b = sc.nextInt();
        System.out.print("Enter the Third number : ");
        int c = sc.nextInt();

        // Condition Checking
//        if(a>b){
//            if(a>c){ // a is greatest
//                System.out.println(a + " is greatest");
//            }
//            else{ // C is greatest
//                System.out.println(c+" is greatest");
//            }
//        }
//        else{
//            if(b>c){ // b is greatest
//                System.out.println(b+" is greatest");
//            }
//            else{ // C is greatest
//                System.out.println(c+" is greatest");
//            }
//        }


        // Using Ternary Operator
        int d = a>b? a>c? a : c : b>c? b:c;
        System.out.println(d + " is greatest");
    }
}
