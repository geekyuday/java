import java.util.Scanner;
public class string {
    public static void main(String[] args) {
        String s = "geekyuday";
        System.out.println(s);
        int a=10,b=20;
        System.out.printf("The sum of %d and %d is %d",a,b,(a+b));
        System.out.format("The sum of %d and %d is %d\n",a,b,(a+b));
        Scanner scan = new Scanner(System.in);
        String name = scan.next(); // only one word
        System.out.println(name);
        String Statement = scan.nextLine(); // takes whole line or statement
        System.out.println(Statement);

    }
}
