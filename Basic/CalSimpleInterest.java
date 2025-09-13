package Basic;
import java.util.Scanner;
public class CalSimpleInterest {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount, time, rate;

        System.out.print("Enter the amount : ");
        amount = sc.nextInt();

        System.out.print("Enter the rate : ");
        rate = sc.nextDouble();

        System.out.print("Enter the time : ");
        time = sc.nextDouble();
        
        double Interest = (amount*time*rate)/100;
        System.out.println("The Simple Interest is : " + Interest);
    }
}
