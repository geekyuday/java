package Loops;

import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int a = sc.nextInt();

        // Table printing logic
        for(int i=1;i<=10;i++){
            //System.out.print((a*i)+" ");
            System.out.println(a+" x "+i+" = "+(a*i));
        }
        sc.close(); // freeing memory
    }
}
