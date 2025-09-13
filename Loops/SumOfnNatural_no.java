package Loops;

import java.util.Scanner;

public class SumOfnNatural_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        // Natural number = 1 2 3 4 5 6 7 8 9 .................................
        int sum = 0;
        for (int i=1;i<=n;i++){
            sum += i;
        }
        System.out.println("Total Sum of Natural No. till "+n+" = "+sum);
        System.out.println("Average = "+ sum/n);
    }
}
