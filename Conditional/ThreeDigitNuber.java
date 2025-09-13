package Conditional;
import java.util.Scanner;
public class ThreeDigitNuber {
    public static void main(String[] args){
        try (Scanner x = new Scanner(System.in)) {
            System.out.print("Enter the number : ");
            int number = x.nextInt();

            if(number >99 && number <1000) System.out.println(number + " is three digit number");
            else System.out.println(number + " is not three digit number");
        }
    }
}
