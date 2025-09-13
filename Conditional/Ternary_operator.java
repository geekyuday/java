package Conditional;

import java.util.Scanner;

public class Ternary_operator {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int a = sc.nextInt();
        System.out.print("Enter the number : ");
        int b = sc.nextInt();
        int c = (a>b)? a : b;
        System.out.println("Greatest : " + c);
    }
}
