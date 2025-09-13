package Conditional;

import java.util.Scanner;

public class AbsolutweValue {
    public static void main(String[] args) { 
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int number = sc.nextInt();

        if(number < 0){
            System.out.println("The absolute value is " + (-1*number));
        }
        else{
            System.out.println("The absolute value is " + number);
        }
    }
    
}
