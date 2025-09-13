package OOPs;

class A{
    public void md1(){
        System.out.println("Md1 of class A");

    }
    public void md2(){
        System.out.println("Md2 of class A");
    }
}
class B extends A{
    public void md3(){
        System.out.println("Md3 of class B");
    }

    @Override
    public void md2() {
        System.out.println("Md2 of class B");
    }
}


public class methodOverriding {
    public static void main(String[] args) {
        B b = new B();
        b.md2();
    }
}
