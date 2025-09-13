package string;

import java.util.Scanner;

public class full_name {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first name : ");
        String firstname = sc.nextLine();   // taking whole line as input
        System.out.print("Enter your last name : ");
        String lastname = sc.next();   // taking input as word ignore after spaces
        System.out.println("Your name is : "+firstname+lastname);
    }
}
