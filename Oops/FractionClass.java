package Oops;

public class FractionClass {
    // HCF or greatest common divisor
    public static int gcd(int num,int deno){
        int min = Math.min(num,deno);
        for(int i=min;i>=1;i--){
            if(num % i == 0 && deno % i == 0){
                return i;
            }
        }
        return min;
    }

    // Add two Fraction
    public static Fraction add(Fraction a,Fraction b){
        int numerator = a.num* b.deno + a.deno* b.num;
        int denominator = a.deno * b.deno;
        Fraction f3 = new Fraction(numerator,denominator);
        return f3;
    }

    public static class Fraction {  // Fraction class
        int num;
        int deno;
    
        public Fraction(int num,int deno){   // Constructor
            this.num = num;
            this.deno = deno;
            simplfy();
        }


        public void simplfy(){
            int hcf = gcd(num,deno);
            num /= hcf;
            deno /= hcf;
        }

    }
    public static void main(String[] args) {
        Fraction f1 = new Fraction(35,21);
        System.out.println(f1.num +"/"+f1.deno);

        Fraction f2 = new Fraction(7,3);
        System.out.println(f2.num +"/"+f2.deno);

        Fraction f3 = add(f1,f2);

        System.out.println("After Adding "+f3.num +"/"+f3.deno);

    }
}