import java.util.Scanner;

public class CalculateCGPA {
    public static void main(string[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter marks of 5 subject");
        float a = scan.nextFloat();
        float b = scan.nextFloat();
        float c = scan.nextFloat();
        float d = scan.nextFloat();
        float e = scan.nextFloat();
        float result = ((a+b+c+d+e)/50);

        System.out.println("CGPA is : "+(result));

    }
}
