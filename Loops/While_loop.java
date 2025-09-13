package Loops;

import java.util.Scanner;

public class While_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean haslearnt = false;
        while(!haslearnt){
            System.out.println("Went to School try to learn");
            System.out.println("Have you understood");
            haslearnt = sc.nextBoolean();
        }
    }
}
