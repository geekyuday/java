package Method7;

public class RecursionFactorial {
    static int fact(int n){
        if(n==1 || n==0) return 1;
        return n*fact(n-1);
    }

    static int fibonacci(int n){
        if(n==0) return 0;
        if(n==1 ) return n;
        else return fibonacci(n-1)+fibonacci(n-2);
    }

    public static void main(String[] args) {
        System.out.println("Factorial is : "+fact(6));
        System.out.println("Fibonacci series is : "+ fibonacci(5));
    }
}
