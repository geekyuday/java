package Conditional;

import java.util.Scanner;

public class validTriangle {
    public static void main(String[] args){
        try (Scanner x = new Scanner(System.in)) {
            System.out.print("Enter the first side : ");
            int a = x.nextInt();

            System.out.print("Enter the Second side : ");
            int b = x.nextInt();
 
            System.out.print("Enter the Third side : ");
            int c = x.nextInt();
            
            if(a+b > c && c+a > b && b+c > a) System.out.println("Valid traingle");
            else System.out.println("Invalid Triangle");
        }
            
    }
}
