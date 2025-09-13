package Basic;
public class CalculatingPercertange {
    public static void main(String[] args) {
        double s1 = 90;
        double s2 = 80;
        double s3 = 95;
        double s4 = 87;
        double s5 = 96;

        double totalMarks = s1+s2+s3+s4+s5;
        double Percentage = (totalMarks/5);

        System.out.println("Percentage : " + Percentage);
    }
}
