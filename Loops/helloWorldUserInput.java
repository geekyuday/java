package Loops;
import java.util.Scanner;

public class helloWorldUserInput {
    public static void main(String[] args) {
        System.out.print("Enter number of Term : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i=0;i<=a;i++){
            System.out.println("Hello Uday");
        }
    }
}
