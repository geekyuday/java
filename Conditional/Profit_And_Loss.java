package Conditional;
import java.util.Scanner;
public class Profit_And_Loss {
    public static void main(String[] args) {
        try (Scanner x = new Scanner(System.in)) {
            int cp,sp;
            System.out.print("Enter Cost Price : ");
            cp = x.nextInt();

            System.out.print("Enter Selling Price : ");
            sp = x.nextInt();

            if(sp==cp) System.out.println("No Profit No Loss");

            else if(sp > cp){
                System.out.println("Profit made of " + (sp-cp));
            }
            else{
                System.out.println("Loss incurred of " + (cp-sp));
            }
        }

    }
}
