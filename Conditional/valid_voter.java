package Conditional;

import java.util.Scanner;

public class valid_voter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age : ");
        int age = sc.nextInt();
        if(age>17) System.out.println("Valid Voter");
        else System.out.println("Invalid Voter");

    }
}
