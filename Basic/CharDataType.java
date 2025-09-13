package Basic;
import java.util.Scanner;
public class CharDataType {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        }

        char ch = 'a';
        System.out.println(ch);

        int x = (int)ch;
        System.out.println("Typecast of a : " + x);
        
    }
}
