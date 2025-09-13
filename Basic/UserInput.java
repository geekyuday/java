package Basic;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Tsking user input : ");
        int a = sc.nextInt();

        float b = sc.nextFloat();
        System.out.println("Sum is : "+(a+b));

        String str = sc.next(); // single string
        System.out.println(str);
        str = sc.nextLine(); 
    }
}
