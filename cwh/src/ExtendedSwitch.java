import java.util.Scanner;
public class ExtendedSwitch {
    public static void main(String[] args) {
        System.out.println("Enter day number");
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();
        switch (x){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Invalid day number");
        }


        // Extended Switch case
        switch (x){
            case 1-> System.out.println("Sunday");
            case 2-> System.out.println("Monday");
            case 3-> System.out.println("Tuesday");
            case 4-> System.out.println("Wednesday");
            case 5-> System.out.println("Thursday");
            case 6-> System.out.println("Friday");
            case 7-> System.out.println("Saturday");
            default -> System.out.println("Invalid day number");
        }
    }
}




