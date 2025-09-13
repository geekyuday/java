package Oops;

public class MethodOverloading {
    public static void main(String[] args) {
        Greet g = new Greet();
        g.greeting();
        g.greeting("Uday");

    }
}
class Greet{
    void greeting(){
        System.out.println("Good Morning");
    }
    void greeting(String s){
        System.out.println("Good Morning "+s);
    }
}
