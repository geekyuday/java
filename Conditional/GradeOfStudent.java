package Conditional;
import java.util.Scanner;
public class GradeOfStudent {
    public static void main(String[] args){
        try (Scanner s = new Scanner(System.in)) {
            System.out.print("Enter the marks of Oops ");
            int oops = s . nextInt();

            System.out.print("Enter the marks of Analog ");
            int analog = s . nextInt();

            System.out.print("Enter the marks of DSA ");
            int DSA = s . nextInt();

            System.out.print("Enter the marks of Math ");
            int Math = s . nextInt();

            System.out.print("Enter the marks of Technical Writing ");
            int tw = s . nextInt();

            double totalMarks = oops + analog + DSA + Math + tw;
            double percentage = totalMarks/5;

            if(percentage > 90) System.out.println(percentage + " Excellent");
            else if(percentage > 80) System.out.println(percentage + " Very good");
            else if(percentage > 70) System.out.println(percentage + " Good");
            else if(percentage > 60) System.out.println(percentage + " Can do better");
            else if(percentage > 50) System.out.println(percentage + " Average");
            else if(percentage > 40) System.out.println(percentage + " Below Average");
            else System.out.println(percentage + " Fail");
        }


    }
}
