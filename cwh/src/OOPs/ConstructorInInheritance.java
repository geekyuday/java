package OOPs;
class base1{
    base1(){
        System.out.println("Base1 constructor called");
    }
    base1(int x){
        System.out.println("Base1 overloaded constructor called with value of x : "+x);
    }
}

class derived1 extends base1{
    derived1(){
       // super(0);   // for calling base class overloaded constructor
        System.out.println("Derived class constructor called");
    }
    derived1(int x, int y){
        super(x);
        System.out.println("i am overloaded derived class constructor with value of y : "+y);
    }
}
class childOFDerived extends derived1{
    childOFDerived(){
        System.out.println("Child of derived class called");
    }
    childOFDerived(int x,int y,int z){
        super(x,y);
        System.out.println("overloaded childOfDerived constructor with z : "+z);
    }
}

public class ConstructorInInheritance {
    public static void main(String[] args) {
        //base1 b = new base1();
       // derived1 d = new derived1();
        //derived1 d1 = new derived1(10,30);

        childOFDerived c = new childOFDerived(10,20,30);
    }
}
