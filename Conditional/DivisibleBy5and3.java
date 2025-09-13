package Conditional;

import java.util.Scanner;

public class DivisibleBy5and3 {
    public static void main(String[] args){
        try (Scanner x = new Scanner(System.in)) {
            System.out.print("Enter the number : ");
            int number = x.nextInt();

            if(number % 5 == 0 && number % 3 == 0)
                System.out.println(number + " is divisible by 5 and 3");
            else System.out.println(number + " is not divisible by 5 and 3");
        }
    }
}
